package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.entity.Professeur;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.ProfesseurService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "Professeur", description = "Professeur API")
@RequestMapping("/api/professeurs")
public class ProfesseurController {

    @Autowired
    private ProfesseurService professeurService;

    @PostMapping("/add")
    public ResponseEntity<?> createProfesseur(@RequestBody ProfesseurDto professeurDto) {
        try {
            Professeur savedProfesseur = professeurService.saveProfesseur(professeurDto);
            return new ResponseEntity<>(savedProfesseur, HttpStatus.CREATED);
        } catch (AlreadyExistsExceptions.EtudiantAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<ProfesseurDto>> getAllProfesseurs() {
        List<ProfesseurDto> professeurDtos = professeurService.getAllProfesseurs();
        return new ResponseEntity<>(professeurDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProfesseurById(@PathVariable Long id) {
        try {
            ProfesseurDto professeurDto = professeurService.getProfesseurById(id);
            return new ResponseEntity<>(professeurDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProfesseur(@PathVariable Long id, @RequestBody ProfesseurDto professeurDto) {
        try {
            Professeur updatedProfesseur = professeurService.updateProfesseur(id, professeurDto);
            return new ResponseEntity<>(updatedProfesseur, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (AlreadyExistsExceptions.EtudiantAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProfesseur(@PathVariable Long id) {
        try {
            professeurService.deleteProfesseur(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/specialite")
    public ResponseEntity<List<ProfesseurDto>> getProfesseursBySpecialite(@RequestParam String specialite) {
        List<ProfesseurDto> professeurDtos = professeurService.getProfesseursBySpecialite(specialite);
        return new ResponseEntity<>(professeurDtos, HttpStatus.OK);
    }
}