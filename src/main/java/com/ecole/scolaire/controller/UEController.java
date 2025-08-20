package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.UEDto;
import com.ecole.scolaire.entity.UE;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.UEService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "UE", description = "UE (Unité d'Enseignement) API")
@RequestMapping("/api/ues")
public class UEController {

    @Autowired
    private UEService ueService;

    @PostMapping("/add")
    public ResponseEntity<?> createUE(@RequestBody UEDto ueDto) {
        try {
            UE savedUE = ueService.saveUE(ueDto);
            return new ResponseEntity<>(savedUE, HttpStatus.CREATED);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException | ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<UEDto>> getAllUEs() {
        List<UEDto> ueDtos = ueService.getAllUEs();
        return new ResponseEntity<>(ueDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUEById(@PathVariable Long id) {
        try {
            UEDto ueDto = ueService.getUEById(id);
            return new ResponseEntity<>(ueDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUE(@PathVariable Long id, @RequestBody UEDto ueDto) {
        try {
            UE updatedUE = ueService.updateUE(id, ueDto);
            return new ResponseEntity<>(updatedUE, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUE(@PathVariable Long id) {
        try {
            ueService.deleteUE(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/programme/{programmeId}")
    public ResponseEntity<List<UEDto>> getUEsByProgramme(@PathVariable Long programmeId) {
        List<UEDto> ueDtos = ueService.getUEsByProgramme(programmeId);
        return new ResponseEntity<>(ueDtos, HttpStatus.OK);
    }

    @GetMapping("/programme/{programmeId}/semestre/{semestreId}")
    public ResponseEntity<List<UEDto>> getUEsByProgrammeAndSemestre(
            @PathVariable Long programmeId, 
            @PathVariable Long semestreId) {
        List<UEDto> ueDtos = ueService.getUEsByProgrammeAndSemestre(programmeId, semestreId);
        return new ResponseEntity<>(ueDtos, HttpStatus.OK);
    }

    @GetMapping("/semestre/{semestreId}")
    public ResponseEntity<List<UEDto>> getUEsBySemestre(@PathVariable Long semestreId) {
        List<UEDto> ueDtos = ueService.getUEsBySemestre(semestreId);
        return new ResponseEntity<>(ueDtos, HttpStatus.OK);
    }
}