package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.ProgrammeDto;
import com.ecole.scolaire.entity.Programme;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.ProgrammeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "Programme", description = "Programme API")
@RequestMapping("/api/programmes")
public class ProgrammeController {

    @Autowired
    private ProgrammeService programmeService;

    @PostMapping("/add")
    public ResponseEntity<?> createProgramme(@RequestBody ProgrammeDto programmeDto) {
        try {
            Programme savedProgramme = programmeService.saveProgramme(programmeDto);
            return new ResponseEntity<>(savedProgramme, HttpStatus.CREATED);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException | ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<ProgrammeDto>> getAllProgrammes() {
        List<ProgrammeDto> programmeDtos = programmeService.getAllProgrammes();
        return new ResponseEntity<>(programmeDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProgrammeById(@PathVariable Long id) {
        try {
            ProgrammeDto programmeDto = programmeService.getProgrammeById(id);
            return new ResponseEntity<>(programmeDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProgramme(@PathVariable Long id, @RequestBody ProgrammeDto programmeDto) {
        try {
            Programme updatedProgramme = programmeService.updateProgramme(id, programmeDto);
            return new ResponseEntity<>(updatedProgramme, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProgramme(@PathVariable Long id) {
        try {
            programmeService.deleteProgramme(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/filiere/{filiereId}")
    public ResponseEntity<List<ProgrammeDto>> getProgrammesByFiliere(@PathVariable Long filiereId) {
        List<ProgrammeDto> programmeDtos = programmeService.getProgrammesByFiliere(filiereId);
        return new ResponseEntity<>(programmeDtos, HttpStatus.OK);
    }

    @GetMapping("/classe/{classeId}")
    public ResponseEntity<List<ProgrammeDto>> getProgrammesByClasse(@PathVariable Long classeId) {
        List<ProgrammeDto> programmeDtos = programmeService.getProgrammesByClasse(classeId);
        return new ResponseEntity<>(programmeDtos, HttpStatus.OK);
    }

    @GetMapping("/professeur/{professeurId}")
    public ResponseEntity<List<ProgrammeDto>> getProgrammesByProfesseur(@PathVariable Long professeurId) {
        List<ProgrammeDto> programmeDtos = programmeService.getProgrammesByProfesseur(professeurId);
        return new ResponseEntity<>(programmeDtos, HttpStatus.OK);
    }
}