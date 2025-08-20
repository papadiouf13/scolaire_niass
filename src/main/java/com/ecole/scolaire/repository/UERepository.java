package com.ecole.scolaire.repository;

import com.ecole.scolaire.entity.UE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UERepository extends JpaRepository<UE, Long> {
    boolean existsByCode(String code);
    List<UE> findByEtatFalse();
    List<UE> findByProgrammeIdAndEtatFalse(Long programmeId);
    List<UE> findByProgrammeIdAndSemestreIdAndEtatFalse(Long programmeId, Long semestreId);
    List<UE> findBySemestreIdAndEtatFalse(Long semestreId);
}