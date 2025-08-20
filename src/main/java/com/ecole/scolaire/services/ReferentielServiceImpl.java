package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.entity.*;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.mapper.ECMapper;
import com.ecole.scolaire.mapper.ProfesseurMapper;
import com.ecole.scolaire.mapper.UEMapper;
import com.ecole.scolaire.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReferentielServiceImpl implements ReferentielService {

    @Autowired
    private ProgrammeRepository programmeRepository;

    @Autowired
    private UERepository ueRepository;

    @Autowired
    private ECRepository ecRepository;

    @Autowired
    private UEMapper ueMapper;

    @Autowired
    private ECMapper ecMapper;

    @Autowired
    private ProfesseurMapper professeurMapper;

    @Autowired
    private VolumeCalculatorService volumeCalculatorService;

    @Override
    public List<UEDto> getReferentielComplet(Long programmeId) {
        // Vérifier que le programme existe
        Programme programme = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + programmeId));

        // Récupérer toutes les UEs du programme
        List<UE> ues = ueRepository.findByProgrammeIdAndEtatFalse(programmeId);
        
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public List<UEDto> getReferentielResume(Long programmeId, Long semestreId) {
        // Vérifier que le programme existe
        Programme programme = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + programmeId));

        // Récupérer les UEs du programme pour le semestre spécifique
        List<UE> ues = ueRepository.findByProgrammeIdAndSemestreIdAndEtatFalse(programmeId, semestreId);
        
        return ues.stream()
                .map(this::mapUEWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public List<ECDto> getECsByUEInProgramme(Long ueId, Long programmeId) {
        // Vérifier que l'UE appartient bien au programme
        UE ue = ueRepository.findById(ueId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + ueId));
        
        if (!ue.getProgramme().getId().equals(programmeId)) {
            throw new ValidationExceptions.NotFoundException("Cette UE n'appartient pas au programme spécifié.");
        }

        // Récupérer les ECs de l'UE
        List<EC> ecs = ecRepository.findByUeIdAndEtatFalse(ueId);
        
        return ecs.stream()
                .map(this::mapECWithCalculatedVolumes)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProfesseurDto> getProfesseursAffectes(Long programmeId) {
        Programme programme = programmeRepository.findById(programmeId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + programmeId));

        // Récupérer les professeurs affectés au programme
        if (programme.getProfesseurs() != null) {
            return programme.getProfesseurs().stream()
                    .filter(prof -> !prof.isEtat()) // Seulement les professeurs actifs
                    .map(professeurMapper::toDto)
                    .collect(Collectors.toList());
        }
        
        return List.of();
    }

    @Override
    public UEDto calculateAndValidateUEVolumes(Long ueId) {
        UE ue = ueRepository.findById(ueId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + ueId));

        // Calculer les volumes à partir des ECs
        List<EC> ecs = ecRepository.findByUeIdAndEtatFalse(ueId);
        VolumeCalculatorService.VolumeCalculationResult volumes = volumeCalculatorService.calculateUEVolumes(ecs);
        
        // Mettre à jour l'UE avec les volumes calculés
        ue.setVht(volumes.getVht());
        ue.setVhp(volumes.getVhp());
        ue.setTpe(volumes.getTpe());
        
        // Sauvegarder les changements
        ue = ueRepository.save(ue);
        
        return ueMapper.toDto(ue);
    }

    @Override
    public ECDto calculateAndValidateECVolumes(Long ecId) {
        EC ec = ecRepository.findById(ecId)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("EC non trouvé avec l'id: " + ecId));

        // Calculer TPE et VHP si VHT est défini
        if (ec.getVht() > 0) {
            Double tpe = volumeCalculatorService.calculateTPE(ec.getVht());
            Double vhp = volumeCalculatorService.calculateVHP(ec.getVht(), tpe);
            
            ec.setTpe(tpe);
            ec.setVhp(vhp);
            
            // Sauvegarder les changements
            ec = ecRepository.save(ec);
        }
        
        return ecMapper.toDto(ec);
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

    /**
     * Map un EC avec ses volumes calculés
     */
    private ECDto mapECWithCalculatedVolumes(EC ec) {
        ECDto ecDto = ecMapper.toDto(ec);
        
        // Recalculer les volumes si nécessaire
        if (ec.getVht() > 0) {
            Double tpe = volumeCalculatorService.calculateTPE(ec.getVht());
            Double vhp = volumeCalculatorService.calculateVHP(ec.getVht(), tpe);
            
            ecDto.setTpeDto(tpe);
            ecDto.setVhpDto(vhp);
        }
        
        return ecDto;
    }
}