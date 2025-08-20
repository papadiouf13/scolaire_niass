package com.ecole.scolaire.repository;

import com.ecole.scolaire.entity.Semestre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SemestreRepository extends JpaRepository<Semestre, Long> {
    List<Semestre> findByEtatFalse();
    List<Semestre> findByAnneeAndEtatFalse(Integer annee);
    List<Semestre> findByAnneeOrderByNumero(Integer annee);
}