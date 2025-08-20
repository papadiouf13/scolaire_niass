package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.SemestreDto;
import com.ecole.scolaire.entity.Semestre;

import java.util.List;

public interface SemestreService {
    Semestre saveSemestre(SemestreDto semestreDto);
    List<SemestreDto> getAllSemestres();
    SemestreDto getSemestreById(Long id);
    Semestre updateSemestre(Long id, SemestreDto semestreDto);
    void deleteSemestre(Long id);
    List<SemestreDto> getSemestresByAnnee(Integer annee);
}