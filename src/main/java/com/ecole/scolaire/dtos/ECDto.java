package com.ecole.scolaire.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ECDto {
    private Long idDto;
    private String libelleDto;
    private String codeDto;
    private String descriptionDto;
    private Integer creditsDto;
    private Double coefficientDto;
    private Integer positionDto;
    private Long ueIdDto;
    private Long professeurIdDto;
    private Double vhtDto;
    private Double vhpDto;
    private Double tpeDto;
    private Double cmDto;
    private Double tpDto;
    private Double tdDto;
    private boolean etatDto;
}