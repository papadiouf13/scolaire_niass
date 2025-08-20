package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.ProfesseurDto;
import com.ecole.scolaire.entity.Professeur;
import com.ecole.scolaire.exceptions.AlreadyExistsExceptions;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.mapper.ProfesseurMapper;
import com.ecole.scolaire.repository.ProfesseurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfesseurServiceImpl implements ProfesseurService {

    @Autowired
    private ProfesseurRepository professeurRepository;

    @Autowired
    private ProfesseurMapper professeurMapper;

    @Override
    public Professeur saveProfesseur(ProfesseurDto professeurDto) {
        if (professeurRepository.existsByEmail(professeurDto.getEmailDto())) {
            throw new AlreadyExistsExceptions.EtudiantAlreadyExistsException("Un professeur avec cet email existe déjà.");
        }
        
        Professeur professeur = professeurMapper.toEntity(professeurDto);
        return professeurRepository.save(professeur);
    }

    @Override
    public List<ProfesseurDto> getAllProfesseurs() {
        List<Professeur> professeurs = professeurRepository.findByEtatFalse();
        return professeurs.stream()
                .map(professeurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProfesseurDto getProfesseurById(Long id) {
        Professeur professeur = professeurRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Professeur non trouvé avec l'id: " + id));
        return professeurMapper.toDto(professeur);
    }

    @Override
    public Professeur updateProfesseur(Long id, ProfesseurDto professeurDto) {
        Professeur existingProfesseur = professeurRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Professeur non trouvé avec l'id: " + id));

        if (!existingProfesseur.getEmail().equals(professeurDto.getEmailDto()) && 
            professeurRepository.existsByEmail(professeurDto.getEmailDto())) {
            throw new AlreadyExistsExceptions.EtudiantAlreadyExistsException("Un professeur avec cet email existe déjà.");
        }

        Professeur updatedProfesseur = professeurMapper.toEntity(professeurDto);
        updatedProfesseur.setId(id);
        return professeurRepository.save(updatedProfesseur);
    }

    @Override
    public void deleteProfesseur(Long id) {
        Professeur professeur = professeurRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Professeur non trouvé avec l'id: " + id));
        professeur.setEtat(true);
        professeurRepository.save(professeur);
    }

    @Override
    public List<ProfesseurDto> getProfesseursBySpecialite(String specialite) {
        List<Professeur> professeurs = professeurRepository.findBySpecialiteContainingIgnoreCase(specialite);
        return professeurs.stream()
                .map(professeurMapper::toDto)
                .collect(Collectors.toList());
    }
}