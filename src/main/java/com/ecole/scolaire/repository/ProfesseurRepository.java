package com.ecole.scolaire.repository;

import com.ecole.scolaire.entity.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {
    boolean existsByEmail(String email);
    List<Professeur> findByEtatFalse();
    List<Professeur> findBySpecialiteContainingIgnoreCase(String specialite);
}