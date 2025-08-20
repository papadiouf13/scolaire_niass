package com.ecole.scolaire.repository;

import com.ecole.scolaire.entity.Programme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgrammeRepository extends JpaRepository<Programme, Long> {
    boolean existsByCode(String code);
    List<Programme> findByEtatFalse();
    List<Programme> findByFiliereIdAndEtatFalse(Long filiereId);
    List<Programme> findByClasseIdAndEtatFalse(Long classeId);
    
    @Query("SELECT p FROM Programme p JOIN p.professeurs prof WHERE prof.id = :professeurId AND p.etat = false")
    List<Programme> findByProfesseurIdAndEtatFalse(@Param("professeurId") Long professeurId);
}