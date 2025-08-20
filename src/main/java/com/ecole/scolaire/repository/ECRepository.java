package com.ecole.scolaire.repository;

import com.ecole.scolaire.entity.EC;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ECRepository extends JpaRepository<EC, Long> {
    boolean existsByCode(String code);
    List<EC> findByEtatFalse();
    List<EC> findByUeIdAndEtatFalse(Long ueId);
    List<EC> findByProfesseurIdAndEtatFalse(Long professeurId);
    int countByUeIdAndEtatFalse(Long ueId);
}