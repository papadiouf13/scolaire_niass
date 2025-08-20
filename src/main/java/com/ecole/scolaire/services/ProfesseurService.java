package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.entity.Professeur;

import java.util.List;

public interface ProfesseurService {
    Professeur saveProfesseur(ProfesseurDto professeurDto);
    List<ProfesseurDto> getAllProfesseurs();
    ProfesseurDto getProfesseurById(Long id);
    Professeur updateProfesseur(Long id, ProfesseurDto professeurDto);
    void deleteProfesseur(Long id);
    List<ProfesseurDto> getProfesseursBySpecialite(String specialite);
}