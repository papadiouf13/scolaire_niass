package com.ecole.scolaire.controller;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.entity.EC;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.GeneralExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.services.ECService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@Tag(name = "EC", description = "EC (Élément Constitutif) API")
@RequestMapping("/api/ecs")
public class ECController {

    @Autowired
    private ECService ecService;

    @PostMapping("/add")
    public ResponseEntity<?> createEC(@RequestBody ECDto ecDto) {
        try {
            EC savedEC = ecService.saveEC(ecDto);
            return new ResponseEntity<>(savedEC, HttpStatus.CREATED);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException | 
                 ValidationExceptions.NotFoundException | 
                 GeneralExceptions.InvalidClasseDataException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @GetMapping
    public ResponseEntity<List<ECDto>> getAllECs() {
        List<ECDto> ecDtos = ecService.getAllECs();
        return new ResponseEntity<>(ecDtos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getECById(@PathVariable Long id) {
        try {
            ECDto ecDto = ecService.getECById(id);
            return new ResponseEntity<>(ecDto, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEC(@PathVariable Long id, @RequestBody ECDto ecDto) {
        try {
            EC updatedEC = ecService.updateEC(id, ecDto);
            return new ResponseEntity<>(updatedEC, HttpStatus.OK);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (AlreadyExistsExceptions.ClasseAlreadyExistsException | 
                 GeneralExceptions.InvalidClasseDataException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEC(@PathVariable Long id) {
        try {
            ecService.deleteEC(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (ValidationExceptions.NotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/ue/{ueId}")
    public ResponseEntity<List<ECDto>> getECsByUE(@PathVariable Long ueId) {
        List<ECDto> ecDtos = ecService.getECsByUE(ueId);
        return new ResponseEntity<>(ecDtos, HttpStatus.OK);
    }

    @GetMapping("/professeur/{professeurId}")
    public ResponseEntity<List<ECDto>> getECsByProfesseur(@PathVariable Long professeurId) {
        List<ECDto> ecDtos = ecService.getECsByProfesseur(professeurId);
        return new ResponseEntity<>(ecDtos, HttpStatus.OK);
    }
}