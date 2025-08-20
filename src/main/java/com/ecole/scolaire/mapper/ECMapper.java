package com.ecole.scolaire.mapper;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.entity.EC;
import com.ecole.scolaire.entity.Professeur;
import com.ecole.scolaire.entity.UE;
import org.springframework.stereotype.Component;

@Component
public class ECMapper {
    public EC toEntity(ECDto ecDto) {
        return EC.builder()
                .id(ecDto.getIdDto())
                .libelle(ecDto.getLibelleDto())
                .code(ecDto.getCodeDto())
                .description(ecDto.getDescriptionDto())
                .credits(ecDto.getCreditsDto())
                .coefficient(ecDto.getCoefficientDto())
                .position(ecDto.getPositionDto())
                .ue(ecDto.getUeIdDto() != null ? 
                    UE.builder().id(ecDto.getUeIdDto()).build() : null)
                .professeur(ecDto.getProfesseurIdDto() != null ? 
                    Professeur.builder().id(ecDto.getProfesseurIdDto()).build() : null)
                .vht(ecDto.getVhtDto() != null ? ecDto.getVhtDto() : 0.0)
                .vhp(ecDto.getVhpDto() != null ? ecDto.getVhpDto() : 0.0)
                .tpe(ecDto.getTpeDto() != null ? ecDto.getTpeDto() : 0.0)
                .cm(ecDto.getCmDto() != null ? ecDto.getCmDto() : 0.0)
                .tp(ecDto.getTpDto() != null ? ecDto.getTpDto() : 0.0)
                .td(ecDto.getTdDto() != null ? ecDto.getTdDto() : 0.0)
                .etat(ecDto.isEtatDto())
                .build();
    }

    public ECDto toDto(EC ec) {
        return ECDto.builder()
                .idDto(ec.getId())
                .libelleDto(ec.getLibelle())
                .codeDto(ec.getCode())
                .descriptionDto(ec.getDescription())
                .creditsDto(ec.getCredits())
                .coefficientDto(ec.getCoefficient())
                .positionDto(ec.getPosition())
                .ueIdDto(ec.getUe() != null ? ec.getUe().getId() : null)
                .professeurIdDto(ec.getProfesseur() != null ? ec.getProfesseur().getId() : null)
                .vhtDto(ec.getVht())
                .vhpDto(ec.getVhp())
                .tpeDto(ec.getTpe())
                .cmDto(ec.getCm())
                .tpDto(ec.getTp())
                .tdDto(ec.getTd())
                .etatDto(ec.isEtat())
                .build();
    }
}