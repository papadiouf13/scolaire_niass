package com.ecole.scolaire.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfesseurDto {
    private Long idDto;
    private String nomDto;
    private String prenomDto;
    private String emailDto;
    private String telephoneDto;
    private String specialiteDto;
    private boolean etatDto;
}