package com.ecole.scolaire.mapper;

import com.ecole.scolaire.dtos.SemestreDto;
import com.ecole.scolaire.entity.Semestre;
import org.springframework.stereotype.Component;

@Component
public class SemestreMapper {
    public Semestre toEntity(SemestreDto semestreDto) {
        return Semestre.builder()
                .id(semestreDto.getIdDto())
                .libelle(semestreDto.getLibelleDto())
                .numero(semestreDto.getNumeroDto())
                .annee(semestreDto.getAnneeDto())
                .etat(semestreDto.isEtatDto())
                .build();
    }

    public SemestreDto toDto(Semestre semestre) {
        return SemestreDto.builder()
                .idDto(semestre.getId())
                .libelleDto(semestre.getLibelle())
                .numeroDto(semestre.getNumero())
                .anneeDto(semestre.getAnnee())
                .etatDto(semestre.isEtat())
                .build();
    }
}