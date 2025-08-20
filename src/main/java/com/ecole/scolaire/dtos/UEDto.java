package com.ecole.scolaire.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UEDto {
    private Long idDto;
    private String libelleDto;
    private String codeDto;
    private String descriptionDto;
    private Integer creditsDto;
    private Double coefficientDto;
    private Long programmeIdDto;
    private Long semestreIdDto;
    private Double vhtDto;
    private Double vhpDto;
    private Double tpeDto;
    private boolean etatDto;
}