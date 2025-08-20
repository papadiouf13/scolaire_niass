package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.SemestreDto;
import com.ecole.scolaire.entity.Semestre;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.SemestreService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "Semestre", description = "Semestre API")
@RequestMapping("/api/semestres")
public class SemestreController {

    @Autowired
    private SemestreService semestreService;

    @PostMapping("/add")
    public ResponseEntity<?> createSemestre(@RequestBody SemestreDto semestreDto) {
        try {
            Semestre savedSemestre = semestreService.saveSemestre(semestreDto);
            return new ResponseEntity<>(savedSemestre, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<SemestreDto>> getAllSemestres() {
        List<SemestreDto> semestreDtos = semestreService.getAllSemestres();
        return new ResponseEntity<>(semestreDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSemestreById(@PathVariable Long id) {
        try {
            SemestreDto semestreDto = semestreService.getSemestreById(id);
            return new ResponseEntity<>(semestreDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSemestre(@PathVariable Long id, @RequestBody SemestreDto semestreDto) {
        try {
            Semestre updatedSemestre = semestreService.updateSemestre(id, semestreDto);
            return new ResponseEntity<>(updatedSemestre, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSemestre(@PathVariable Long id) {
        try {
            semestreService.deleteSemestre(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/annee/{annee}")
    public ResponseEntity<List<SemestreDto>> getSemestresByAnnee(@PathVariable Integer annee) {
        List<SemestreDto> semestreDtos = semestreService.getSemestresByAnnee(annee);
        return new ResponseEntity<>(semestreDtos, HttpStatus.OK);
    }
}