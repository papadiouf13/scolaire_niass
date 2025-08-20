package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.entity.UE;

import java.util.List;

public interface UEService {
    UE saveUE(UEDto ueDto);
    List<UEDto> getAllUEs();
    UEDto getUEById(Long id);
    UE updateUE(Long id, UEDto ueDto);
    void deleteUE(Long id);
    List<UEDto> getUEsByProgramme(Long programmeId);
    List<UEDto> getUEsByProgrammeAndSemestre(Long programmeId, Long semestreId);
    List<UEDto> getUEsBySemestre(Long semestreId);
}