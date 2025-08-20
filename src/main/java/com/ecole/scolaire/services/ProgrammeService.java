package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ProgrammeDto;
import com.ecole.scolaire.entity.Programme;

import java.util.List;

public interface ProgrammeService {
    Programme saveProgramme(ProgrammeDto programmeDto);
    List<ProgrammeDto> getAllProgrammes();
    ProgrammeDto getProgrammeById(Long id);
    Programme updateProgramme(Long id, ProgrammeDto programmeDto);
    void deleteProgramme(Long id);
    List<ProgrammeDto> getProgrammesByFiliere(Long filiereId);
    List<ProgrammeDto> getProgrammesByClasse(Long classeId);
    List<ProgrammeDto> getProgrammesByProfesseur(Long professeurId);
}