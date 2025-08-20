package com.ecole.scolaire.mapper;

import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.entity.Professeur;
import org.springframework.stereotype.Component;

@Component
public class ProfesseurMapper {
    public Professeur toEntity(ProfesseurDto professeurDto) {
        return Professeur.builder()
                .id(professeurDto.getIdDto())
                .nom(professeurDto.getNomDto())
                .prenom(professeurDto.getPrenomDto())
                .email(professeurDto.getEmailDto())
                .telephone(professeurDto.getTelephoneDto())
                .specialite(professeurDto.getSpecialiteDto())
                .etat(professeurDto.isEtatDto())
                .build();
    }

    public ProfesseurDto toDto(Professeur professeur) {
        return ProfesseurDto.builder()
                .idDto(professeur.getId())
                .nomDto(professeur.getNom())
                .prenomDto(professeur.getPrenom())
                .emailDto(professeur.getEmail())
                .telephoneDto(professeur.getTelephone())
                .specialiteDto(professeur.getSpecialite())
                .etatDto(professeur.isEtat())
                .build();
    }
}