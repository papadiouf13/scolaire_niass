package com.ecole.scolaire.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
public class EC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @Column(unique = true, nullable = false)
    private String code; // Auto-generated: position + code UE

    private String description;

    @Column(nullable = false)
    private Integer credits;

    @Column(nullable = false)
    private Double coefficient;

    @Column(nullable = false)
    private Integer position; // 1, 2, ou 3 (max 3 ECs par UE)

    @ManyToOne
    @JoinColumn(name = "ue_id", nullable = false)
    @JsonBackReference
    private UE ue;

    @ManyToOne
    @JoinColumn(name = "professeur_id")
    private Professeur professeur;

    // Volumes horaires pour l'EC
    @Column(nullable = false)
    @Builder.Default
    private Double vht = 0.0; // Volume Horaire Total (défini manuellement)

    @Column(nullable = false)
    @Builder.Default
    private Double vhp = 0.0; // Volume Horaire Présentiel (calculé: VHT - TPE)

    @Column(nullable = false)
    @Builder.Default
    private Double tpe = 0.0; // Travail Personnel Étudiant (calculé: 50% de VHT)

    // Répartition du VHP
    @Column(nullable = false)
    @Builder.Default
    private Double cm = 0.0; // Cours Magistral

    @Column(nullable = false)
    @Builder.Default
    private Double tp = 0.0; // Travaux Pratiques

    @Column(nullable = false)
    @Builder.Default
    private Double td = 0.0; // Travaux Dirigés

    @Column(columnDefinition = "boolean default false")
    private boolean etat;
}