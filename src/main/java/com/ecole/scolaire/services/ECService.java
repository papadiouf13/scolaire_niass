package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ECDto;
import com.ecole.scolaire.entity.EC;

import java.util.List;

public interface ECService {
    EC saveEC(ECDto ecDto);
    List<ECDto> getAllECs();
    ECDto getECById(Long id);
    EC updateEC(Long id, ECDto ecDto);
    void deleteEC(Long id);
    List<ECDto> getECsByUE(Long ueId);
    List<ECDto> getECsByProfesseur(Long professeurId);
}