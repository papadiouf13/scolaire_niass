package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.ReferentielService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "Référentiel", description = "Référentiel API - Module principal pour la gestion du référentiel")
@RequestMapping("/api/referentiel")
public class ReferentielController {

    @Autowired
    private ReferentielService referentielService;

    /**
     * Récupère le référentiel complet d'un programme (mode "All")
     * Affiche un résumé du programme complet avec toutes les UEs
     */
    @GetMapping("/programme/{programmeId}/all")
    public ResponseEntity<?> getReferentielComplet(@PathVariable Long programmeId) {
        try {
            List<UEDto> ues = referentielService.getReferentielComplet(programmeId);
            return new ResponseEntity<>(ues, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Récupère le résumé du référentiel pour un semestre donné (mode "Résumé")
     * Affiche uniquement les UEs et ECs correspondants au semestre
     */
    @GetMapping("/programme/{programmeId}/semestre/{semestreId}")
    public ResponseEntity<?> getReferentielResume(
            @PathVariable Long programmeId,
            @PathVariable Long semestreId) {
        try {
            List<UEDto> ues = referentielService.getReferentielResume(programmeId, semestreId);
            return new ResponseEntity<>(ues, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Récupère les ECs liés à une UE dans le contexte d'un programme
     * En cliquant sur le "+" d'une UE, seuls les ECs liés à cette UE dans le programme cible sont visibles
     */
    @GetMapping("/programme/{programmeId}/ue/{ueId}/ecs")
    public ResponseEntity<?> getECsByUEInProgramme(
            @PathVariable Long programmeId,
            @PathVariable Long ueId) {
        try {
            List<ECDto> ecs = referentielService.getECsByUEInProgramme(ueId, programmeId);
            return new ResponseEntity<>(ecs, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Récupère les professeurs affectés à un programme
     * Uniquement les professeurs affectés au programme sont visibles
     */
    @GetMapping("/programme/{programmeId}/professeurs")
    public ResponseEntity<?> getProfesseursAffectes(@PathVariable Long programmeId) {
        try {
            List<ProfesseurDto> professeurs = referentielService.getProfesseursAffectes(programmeId);
            return new ResponseEntity<>(professeurs, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Calcule et valide les volumes horaires d'une UE
     * Recalcule automatiquement VHT, VHP, TPE à partir des ECs
     */
    @PostMapping("/ue/{ueId}/calculate-volumes")
    public ResponseEntity<?> calculateUEVolumes(@PathVariable Long ueId) {
        try {
            UEDto ueDto = referentielService.calculateAndValidateUEVolumes(ueId);
            return new ResponseEntity<>(ueDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Calcule et valide les volumes horaires d'un EC
     * Recalcule automatiquement TPE et VHP à partir du VHT
     */
    @PostMapping("/ec/{ecId}/calculate-volumes")
    public ResponseEntity<?> calculateECVolumes(@PathVariable Long ecId) {
        try {
            ECDto ecDto = referentielService.calculateAndValidateECVolumes(ecId);
            return new ResponseEntity<>(ecDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}