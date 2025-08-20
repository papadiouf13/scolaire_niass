package com.ecole.scolaire.mapper;

import com.ecole.scolaire.dtos.ProgrammeDto;
import com.ecole.scolaire.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProgrammeMapper {
    public Programme toEntity(ProgrammeDto programmeDto) {
        return Programme.builder()
                .id(programmeDto.getIdDto())
                .libelle(programmeDto.getLibelleDto())
                .code(programmeDto.getCodeDto())
                .description(programmeDto.getDescriptionDto())
                .filiere(programmeDto.getFiliereIdDto() != null ? 
                    Filiere.builder().id(programmeDto.getFiliereIdDto()).build() : null)
                .classe(programmeDto.getClasseIdDto() != null ? 
                    Classe.builder().id(programmeDto.getClasseIdDto()).build() : null)
                .etat(programmeDto.isEtatDto())
                .build();
    }

    public ProgrammeDto toDto(Programme programme) {
        return ProgrammeDto.builder()
                .idDto(programme.getId())
                .libelleDto(programme.getLibelle())
                .codeDto(programme.getCode())
                .descriptionDto(programme.getDescription())
                .filiereIdDto(programme.getFiliere() != null ? programme.getFiliere().getId() : null)
                .classeIdDto(programme.getClasse() != null ? programme.getClasse().getId() : null)
                .professeurIdsDto(programme.getProfesseurs() != null ? 
                    programme.getProfesseurs().stream()
                        .map(Professeur::getId)
                        .collect(Collectors.toList()) : null)
                .etatDto(programme.isEtat())
                .build();
    }
}