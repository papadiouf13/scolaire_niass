package com.ecole.scolaire.mapper;

import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.entity.Programme;
import com.ecole.scolaire.entity.Semestre;
import com.ecole.scolaire.entity.UE;
import org.springframework.stereotype.Component;

@Component
public class UEMapper {
    public UE toEntity(UEDto ueDto) {
        return UE.builder()
                .id(ueDto.getIdDto())
                .libelle(ueDto.getLibelleDto())
                .code(ueDto.getCodeDto())
                .description(ueDto.getDescriptionDto())
                .credits(ueDto.getCreditsDto())
                .coefficient(ueDto.getCoefficientDto())
                .programme(ueDto.getProgrammeIdDto() != null ? 
                    Programme.builder().id(ueDto.getProgrammeIdDto()).build() : null)
                .semestre(ueDto.getSemestreIdDto() != null ? 
                    Semestre.builder().id(ueDto.getSemestreIdDto()).build() : null)
                .vht(ueDto.getVhtDto() != null ? ueDto.getVhtDto() : 0.0)
                .vhp(ueDto.getVhpDto() != null ? ueDto.getVhpDto() : 0.0)
                .tpe(ueDto.getTpeDto() != null ? ueDto.getTpeDto() : 0.0)
                .etat(ueDto.isEtatDto())
                .build();
    }

    public UEDto toDto(UE ue) {
        return UEDto.builder()
                .idDto(ue.getId())
                .libelleDto(ue.getLibelle())
                .codeDto(ue.getCode())
                .descriptionDto(ue.getDescription())
                .creditsDto(ue.getCredits())
                .coefficientDto(ue.getCoefficient())
                .programmeIdDto(ue.getProgramme() != null ? ue.getProgramme().getId() : null)
                .semestreIdDto(ue.getSemestre() != null ? ue.getSemestre().getId() : null)
                .vhtDto(ue.getVht())
                .vhpDto(ue.getVhp())
                .tpeDto(ue.getTpe())
                .etatDto(ue.isEtat())
                .build();
    }
}