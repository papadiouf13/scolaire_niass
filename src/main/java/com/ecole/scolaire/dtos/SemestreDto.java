package com.ecole.scolaire.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SemestreDto {
    private Long idDto;
    private String libelleDto;
    private Integer numeroDto;
    private Integer anneeDto;
    private boolean etatDto;
}