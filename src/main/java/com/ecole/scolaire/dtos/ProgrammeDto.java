package com.ecole.scolaire.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgrammeDto {
    private Long idDto;
    private String libelleDto;
    private String codeDto;
    private String descriptionDto;
    private Long filiereIdDto;
    private Long classeIdDto;
    private List<Long> professeurIdsDto;
    private boolean etatDto;
}