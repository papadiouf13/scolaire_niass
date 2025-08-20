package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.dtos.UEDto;

import java.util.List;

/**
 * Service principal pour le module Référentiel
 * Gère la logique métier spécifique au référentiel
 */
public interface ReferentielService {
    
    /**
     * Récupère le référentiel complet d'un programme (mode "All")
     */
    List<UEDto> getReferentielComplet(Long programmeId);
    
    /**
     * Récupère le résumé du référentiel pour un semestre donné (mode "Résumé")
     */
    List<UEDto> getReferentielResume(Long programmeId, Long semestreId);
    
    /**
     * Récupère les ECs liés à une UE dans le contexte d'un programme
     */
    List<ECDto> getECsByUEInProgramme(Long ueId, Long programmeId);
    
    /**
     * Récupère les professeurs affectés à un programme
     */
    List<com.ecole.scolaire.dtos.ProfesseurDto> getProfesseursAffectes(Long programmeId);
    
    /**
     * Valide et calcule les volumes horaires d'une UE
     */
    UEDto calculateAndValidateUEVolumes(Long ueId);
    
    /**
     * Valide et calcule les volumes horaires d'un EC
     */
    ECDto calculateAndValidateECVolumes(Long ecId);
}