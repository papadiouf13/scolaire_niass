package com.ecole.scolaire.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Semestre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @Column(nullable = false)
    private Integer numero; // 1, 2, 3, etc.

    @Column(nullable = false)
    private Integer annee; // Année académique

    @Column(columnDefinition = "boolean default false")
    private boolean etat;
}