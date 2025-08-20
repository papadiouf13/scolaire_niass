package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.entity.*;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.exceptions.GeneralExceptions;
import com.ecole.scolaire.mapper.ECMapper;
import com.ecole.scolaire.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ECServiceImpl implements ECService {

    @Autowired
    private ECRepository ecRepository;

    @Autowired
    private UERepository ueRepository;

    @Autowired
    private ProfesseurRepository professeurRepository;

    @Autowired
    private ECMapper ecMapper;

    @Autowired
    private CodeGeneratorService codeGeneratorService;

    @Autowired
    private VolumeCalculatorService volumeCalculatorService;

    @Override
    public EC saveEC(ECDto ecDto) {
        EC ec = ecMapper.toEntity(ecDto);
        
        // Vérifier et associer l'UE
        if (ecDto.getUeIdDto() != null) {
            UE ue = ueRepository.findById(ecDto.getUeIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + ecDto.getUeIdDto()));
            ec.setUe(ue);
            
            // Vérifier que l'UE n'a pas déjà 3 ECs
            int existingECCount = ecRepository.countByUeIdAndEtatFalse(ue.getId());
            if (existingECCount >= 3) {
                throw new GeneralExceptions.InvalidClasseDataException("Une UE ne peut avoir que 3 ECs maximum.");
            }
        }

        // Vérifier et associer le professeur (optionnel)
        if (ecDto.getProfesseurIdDto() != null) {
            Professeur professeur = professeurRepository.findById(ecDto.getProfesseurIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Professeur non trouvé avec l'id: " + ecDto.getProfesseurIdDto()));
            ec.setProfesseur(professeur);
        }

        // Déterminer la position de l'EC dans l'UE
        if (ec.getPosition() == null) {
            int position = ecRepository.countByUeIdAndEtatFalse(ec.getUe().getId()) + 1;
            ec.setPosition(position);
        }

        // Générer le code EC automatiquement si pas fourni
        if (ec.getCode() == null || ec.getCode().isEmpty()) {
            String generatedCode = codeGeneratorService.generateECCode(ec.getUe().getCode(), ec.getPosition());
            
            // S'assurer que le code est unique
            while (ecRepository.existsByCode(generatedCode)) {
                ec.setPosition(ec.getPosition() + 1);
                generatedCode = codeGeneratorService.generateECCode(ec.getUe().getCode(), ec.getPosition());
            }
            
            ec.setCode(generatedCode);
        } else {
            // Vérifier l'unicité du code fourni
            if (ecRepository.existsByCode(ec.getCode())) {
                throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Un EC avec ce code existe déjà.");
            }
        }

        // Calculer automatiquement TPE et VHP si VHT est fourni
        if (ec.getVht() > 0) {
            calculateVolumes(ec);
        }

        // Valider la répartition CM + TP + TD = VHP
        if (ec.getVhp() > 0) {
            if (!volumeCalculatorService.validateVHPDistribution(ec.getVhp(), ec.getCm(), ec.getTp(), ec.getTd())) {
                throw new GeneralExceptions.InvalidClasseDataException("La somme CM + TP + TD doit être égale au VHP.");
            }
        }

        return ecRepository.save(ec);
    }

    @Override
    public List<ECDto> getAllECs() {
        List<EC> ecs = ecRepository.findByEtatFalse();
        return ecs.stream()
                .map(ecMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ECDto getECById(Long id) {
        EC ec = ecRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("EC non trouvé avec l'id: " + id));
        return ecMapper.toDto(ec);
    }

    @Override
    public EC updateEC(Long id, ECDto ecDto) {
        EC existingEC = ecRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("EC non trouvé avec l'id: " + id));

        // Vérifier l'unicité du code s'il a changé
        if (!existingEC.getCode().equals(ecDto.getCodeDto()) && 
            ecRepository.existsByCode(ecDto.getCodeDto())) {
            throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Un EC avec ce code existe déjà.");
        }

        EC updatedEC = ecMapper.toEntity(ecDto);
        updatedEC.setId(id);
        
        // Vérifier et associer l'UE
        if (ecDto.getUeIdDto() != null) {
            UE ue = ueRepository.findById(ecDto.getUeIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("UE non trouvée avec l'id: " + ecDto.getUeIdDto()));
            updatedEC.setUe(ue);
        }

        // Vérifier et associer le professeur (optionnel)
        if (ecDto.getProfesseurIdDto() != null) {
            Professeur professeur = professeurRepository.findById(ecDto.getProfesseurIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Professeur non trouvé avec l'id: " + ecDto.getProfesseurIdDto()));
            updatedEC.setProfesseur(professeur);
        }

        // Recalculer automatiquement TPE et VHP si VHT a changé
        if (updatedEC.getVht() > 0) {
            calculateVolumes(updatedEC);
        }

        // Valider la répartition CM + TP + TD = VHP
        if (updatedEC.getVhp() > 0) {
            if (!volumeCalculatorService.validateVHPDistribution(updatedEC.getVhp(), updatedEC.getCm(), updatedEC.getTp(), updatedEC.getTd())) {
                throw new GeneralExceptions.InvalidClasseDataException("La somme CM + TP + TD doit être égale au VHP.");
            }
        }

        return ecRepository.save(updatedEC);
    }

    @Override
    public void deleteEC(Long id) {
        EC ec = ecRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("EC non trouvé avec l'id: " + id));
        ec.setEtat(true);
        ecRepository.save(ec);
    }

    @Override
    public List<ECDto> getECsByUE(Long ueId) {
        List<EC> ecs = ecRepository.findByUeIdAndEtatFalse(ueId);
        return ecs.stream()
                .map(ecMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ECDto> getECsByProfesseur(Long professeurId) {
        List<EC> ecs = ecRepository.findByProfesseurIdAndEtatFalse(professeurId);
        return ecs.stream()
                .map(ecMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Calcule automatiquement TPE et VHP à partir du VHT
     */
    private void calculateVolumes(EC ec) {
        Double tpe = volumeCalculatorService.calculateTPE(ec.getVht());
        Double vhp = volumeCalculatorService.calculateVHP(ec.getVht(), tpe);
        
        ec.setTpe(tpe);
        ec.setVhp(vhp);
    }
}