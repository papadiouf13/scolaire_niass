package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.entity.*;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.mapper.UEMapper;
import com.ecole.scolaire.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UEServiceImpl implements UEService {

    @Autowired
    private UERepository ueRepository;

    @Autowired
    private ProgrammeRepository programmeRepository;

    @Autowired
    private SemestreRepository semestreRepository;

    @Autowired
    private ECRepository ecRepository;

    @Autowired
    private UEMapper ueMapper;

    @Autowired
    private CodeGeneratorService codeGeneratorService;

    @Autowired
    private VolumeCalculatorService volumeCalculatorService;

    @Override
    public UE saveUE(UEDto ueDto) {
        UE ue = ueMapper.toEntity(ueDto);
        
        // Vérifier et associer le programme
        if (ueDto.getProgrammeIdDto() != null) {
            Programme programme = programmeRepository.findById(ueDto.getProgrammeIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + ueDto.getProgrammeIdDto()));
            ue.setProgramme(programme);
        }

        // Vérifier et associer le semestre
        if (ueDto.getSemestreIdDto() != null) {
            Semestre semestre = semestreRepository.findById(ueDto.getSemestreIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Semestre non trouvé avec l'id: " + ueDto.getSemestreIdDto()));
            ue.setSemestre(semestre);
        }

        // Générer le code UE automatiquement si pas fourni
        if (ue.getCode() == null || ue.getCode().isEmpty()) {
            String initiales = codeGeneratorService.extractInitials(ue.getLibelle());
            Integer annee = ue.getSemestre() != null ? ue.getSemestre().getAnnee() : 1;
            Integer semestre = ue.getSemestre() != null ? ue.getSemestre().getNumero() : 1;
            
            // Trouver la prochaine position disponible pour cette UE
            Integer position = getNextUEPosition(ue.getProgramme().getId(), ue.getSemestre().getId());
            
            String generatedCode = codeGeneratorService.generateUECode(initiales, annee, semestre, position);
            
            // S'assurer que le code est unique
            while (ueRepository.existsByCode(generatedCode)) {
                position++;
                generatedCode = codeGeneratorService.generateUECode(initiales, annee, semestre, position);
            }
            
            ue.setCode(generatedCode);
        } else {
            // Vérifier l'unicité du code fourni
            if (ueRepository.existsByCode(ue.getCode())) {
                throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Une UE avec ce code existe déjà.");
            }
        }

        return ueRepository.save(ue);
    }

    @Override
    public List<UEDto> getAllUEs() {
        List<UE> ues = ueRepository.findByEtatFalse();
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public UEDto getUEById(Long id) {
        UE ue = ueRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + id));
        return mapUEWithCalculatedVolumes(ue);
    }

    @Override
    public UE updateUE(Long id, UEDto ueDto) {
        UE existingUE = ueRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + id));

        // Vérifier l'unicité du code s'il a changé
        if (!existingUE.getCode().equals(ueDto.getCodeDto()) && 
            ueRepository.existsByCode(ueDto.getCodeDto())) {
            throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Une UE avec ce code existe déjà.");
        }

        UE updatedUE = ueMapper.toEntity(ueDto);
        updatedUE.setId(id);
        
        // Vérifier et associer le programme
        if (ueDto.getProgrammeIdDto() != null) {
            Programme programme = programmeRepository.findById(ueDto.getProgrammeIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + ueDto.getProgrammeIdDto()));
            updatedUE.setProgramme(programme);
        }

        // Vérifier et associer le semestre
        if (ueDto.getSemestreIdDto() != null) {
            Semestre semestre = semestreRepository.findById(ueDto.getSemestreIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Semestre non trouvé avec l'id: " + ueDto.getSemestreIdDto()));
            updatedUE.setSemestre(semestre);
        }

        return ueRepository.save(updatedUE);
    }

    @Override
    public void deleteUE(Long id) {
        UE ue = ueRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + id));
        ue.setEtat(true);
        ueRepository.save(ue);
    }

    @Override
    public List<UEDto> getUEsByProgramme(Long programmeId) {
        List<UE> ues = ueRepository.findByProgrammeIdAndEtatFalse(programmeId);
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public List<UEDto> getUEsByProgrammeAndSemestre(Long programmeId, Long semestreId) {
        List<UE> ues = ueRepository.findByProgrammeIdAndSemestreIdAndEtatFalse(programmeId, semestreId);
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public List<UEDto> getUEsBySemestre(Long semestreId) {
        List<UE> ues = ueRepository.findBySemestreIdAndEtatFalse(semestreId);
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    /**
     * Trouve la prochaine position disponible pour une UE dans un programme/semestre
     */
    private Integer getNextUEPosition(Long programmeId, Long semestreId) {
        List<UE> existingUEs = ueRepository.findByProgrammeIdAndSemestreIdAndEtatFalse(programmeId, semestreId);
        return existingUEs.size() + 1;
    }

    /**
     * Map une UE en calculant automatiquement ses volumes à partir de ses ECs
     */
    private UEDto mapUEWithCalculatedVolumes(UE ue) {
        UEDto ueDto = ueMapper.toDto(ue);
        
        // Calculer les volumes totaux à partir des ECs
        List<EC> ecs = ecRepository.findByUeIdAndEtatFalse(ue.getId());
        VolumeCalculatorService.VolumeCalculationResult volumes = volumeCalculatorService.calculateUEVolumes(ecs);
        
        ueDto.setVhtDto(volumes.getVht());
        ueDto.setVhpDto(volumes.getVhp());
        ueDto.setTpeDto(volumes.getTpe());
        
        return ueDto;
    }
}