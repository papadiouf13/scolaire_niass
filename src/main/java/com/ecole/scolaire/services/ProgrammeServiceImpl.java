package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ProgrammeDto;
import com.ecole.scolaire.entity.*;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.mapper.ProgrammeMapper;
import com.ecole.scolaire.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgrammeServiceImpl implements ProgrammeService {

    @Autowired
    private ProgrammeRepository programmeRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private ProfesseurRepository professeurRepository;

    @Autowired
    private ProgrammeMapper programmeMapper;

    @Override
    public Programme saveProgramme(ProgrammeDto programmeDto) {
        if (programmeRepository.existsByCode(programmeDto.getCodeDto())) {
            throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Un programme avec ce code existe déjà.");
        }

        Programme programme = programmeMapper.toEntity(programmeDto);
        
        // Vérifier et associer la filière
        if (programmeDto.getFiliereIdDto() != null) {
            Filiere filiere = filiereRepository.findById(programmeDto.getFiliereIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Filière non trouvée avec l'id: " + programmeDto.getFiliereIdDto()));
            programme.setFiliere(filiere);
        }

        // Vérifier et associer la classe
        if (programmeDto.getClasseIdDto() != null) {
            Classe classe = classeRepository.findById(programmeDto.getClasseIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Classe non trouvée avec l'id: " + programmeDto.getClasseIdDto()));
            programme.setClasse(classe);
        }

        // Associer les professeurs
        if (programmeDto.getProfesseurIdsDto() != null && !programmeDto.getProfesseurIdsDto().isEmpty()) {
            List<Professeur> professeurs = professeurRepository.findAllById(programmeDto.getProfesseurIdsDto());
            programme.setProfesseurs(professeurs);
        }

        return programmeRepository.save(programme);
    }

    @Override
    public List<ProgrammeDto> getAllProgrammes() {
        List<Programme> programmes = programmeRepository.findByEtatFalse();
        return programmes.stream()
                .map(programmeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProgrammeDto getProgrammeById(Long id) {
        Programme programme = programmeRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + id));
        return programmeMapper.toDto(programme);
    }

    @Override
    public Programme updateProgramme(Long id, ProgrammeDto programmeDto) {
        Programme existingProgramme = programmeRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + id));

        if (!existingProgramme.getCode().equals(programmeDto.getCodeDto()) && 
            programmeRepository.existsByCode(programmeDto.getCodeDto())) {
            throw new AlreadyExistsExceptions.ClasseAlreadyExistsException("Un programme avec ce code existe déjà.");
        }

        Programme updatedProgramme = programmeMapper.toEntity(programmeDto);
        updatedProgramme.setId(id);
        
        // Vérifier et associer la filière
        if (programmeDto.getFiliereIdDto() != null) {
            Filiere filiere = filiereRepository.findById(programmeDto.getFiliereIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Filière non trouvée avec l'id: " + programmeDto.getFiliereIdDto()));
            updatedProgramme.setFiliere(filiere);
        }

        // Vérifier et associer la classe
        if (programmeDto.getClasseIdDto() != null) {
            Classe classe = classeRepository.findById(programmeDto.getClasseIdDto())
                    .orElseThrow(() -> new ValidationExceptions.NotFoundException("Classe non trouvée avec l'id: " + programmeDto.getClasseIdDto()));
            updatedProgramme.setClasse(classe);
        }

        // Associer les professeurs
        if (programmeDto.getProfesseurIdsDto() != null && !programmeDto.getProfesseurIdsDto().isEmpty()) {
            List<Professeur> professeurs = professeurRepository.findAllById(programmeDto.getProfesseurIdsDto());
            updatedProgramme.setProfesseurs(professeurs);
        }

        return programmeRepository.save(updatedProgramme);
    }

    @Override
    public void deleteProgramme(Long id) {
        Programme programme = programmeRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Programme non trouvé avec l'id: " + id));
        programme.setEtat(true);
        programmeRepository.save(programme);
    }

    @Override
    public List<ProgrammeDto> getProgrammesByFiliere(Long filiereId) {
        List<Programme> programmes = programmeRepository.findByFiliereIdAndEtatFalse(filiereId);
        return programmes.stream()
                .map(programmeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgrammeDto> getProgrammesByClasse(Long classeId) {
        List<Programme> programmes = programmeRepository.findByClasseIdAndEtatFalse(classeId);
        return programmes.stream()
                .map(programmeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgrammeDto> getProgrammesByProfesseur(Long professeurId) {
        List<Programme> programmes = programmeRepository.findByProfesseurIdAndEtatFalse(professeurId);
        return programmes.stream()
                .map(programmeMapper::toDto)
                .collect(Collectors.toList());
    }
}