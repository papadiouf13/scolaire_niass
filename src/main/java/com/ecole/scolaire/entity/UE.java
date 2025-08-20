package com.ecole.scolaire.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class UE {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @Column(unique = true, nullable = false)
    private String code; // Auto-generated: 3 lettres + 4 caractères (XYZW)

    private String description;

    @Column(nullable = false)
    private Integer credits;

    @Column(nullable = false)
    private Double coefficient;

    @ManyToOne
    @JoinColumn(name = "programme_id", nullable = false)
    @JsonBackReference
    private Programme programme;

    @ManyToOne
    @JoinColumn(name = "semestre_id", nullable = false)
    private Semestre semestre;

    @OneToMany(mappedBy = "ue", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<EC> ecs;

    // Champs pour calculer les volumes horaires au niveau UE (somme des ECs)
    @Column(nullable = false)
    @Builder.Default
    private Double vht = 0.0; // Volume Horaire Total

    @Column(nullable = false)
    @Builder.Default
    private Double vhp = 0.0; // Volume Horaire Présentiel

    @Column(nullable = false)
    @Builder.Default
    private Double tpe = 0.0; // Travail Personnel Étudiant

    @Column(columnDefinition = "boolean default false")
    private boolean etat;
}