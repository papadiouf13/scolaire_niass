package com.ecole.scolaire.services;

import com.ecole.scolaire.dtos.SemestreDto;
import com.ecole.scolaire.entity.Semestre;
import com.ecole.scolaire.exceptions.ValidationExceptions;
import com.ecole.scolaire.mapper.SemestreMapper;
import com.ecole.scolaire.repository.SemestreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SemestreServiceImpl implements SemestreService {

    @Autowired
    private SemestreRepository semestreRepository;

    @Autowired
    private SemestreMapper semestreMapper;

    @Override
    public Semestre saveSemestre(SemestreDto semestreDto) {
        Semestre semestre = semestreMapper.toEntity(semestreDto);
        return semestreRepository.save(semestre);
    }

    @Override
    public List<SemestreDto> getAllSemestres() {
        List<Semestre> semestres = semestreRepository.findByEtatFalse();
        return semestres.stream()
                .map(semestreMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public SemestreDto getSemestreById(Long id) {
        Semestre semestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Semestre non trouvé avec l'id: " + id));
        return semestreMapper.toDto(semestre);
    }

    @Override
    public Semestre updateSemestre(Long id, SemestreDto semestreDto) {
        Semestre existingSemestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Semestre non trouvé avec l'id: " + id));

        Semestre updatedSemestre = semestreMapper.toEntity(semestreDto);
        updatedSemestre.setId(id);
        return semestreRepository.save(updatedSemestre);
    }

    @Override
    public void deleteSemestre(Long id) {
        Semestre semestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ValidationExceptions.NotFoundException("Semestre non trouvé avec l'id: " + id));
        semestre.setEtat(true);
        semestreRepository.save(semestre);
    }

    @Override
    public List<SemestreDto> getSemestresByAnnee(Integer annee) {
        List<Semestre> semestres = semestreRepository.findByAnneeOrderByNumero(annee);
        return semestres.stream()
                .map(semestreMapper::toDto)
                .collect(Collectors.toList());
    }
}