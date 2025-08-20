# Module Référentiel - Documentation Technique

## Vue d'ensemble

Le module Référentiel est une extension du module Programme qui fournit une gestion avancée des référentiels de programmes scolaires avec des spécificités académiques.

## Fonctionnalités principales

### 1. Structure académique
- **Programmes** : Conteneur principal des éléments pédagogiques
- **UE (Unités d'Enseignement)** : Groupes de matières cohérents
- **EC (Éléments Constitutifs)** : Matières individuelles (max 3 par UE)
- **Professeurs** : Enseignants affectés aux programmes
- **Semestres** : Périodes académiques

### 2. Génération automatique de codes
- **Codes UE** : Format XXX#### (3 lettres + 4 chiffres)
  - Exemple: `MAI1205` pour "Mathématiques Appliquées Informatique", année 1, semestre 2, position 05
- **Codes EC** : Format #XXX#### (position + code UE)
  - Exemple: `1MAI1205` pour le 1er EC de l'UE MAI1205

### 3. Calculs automatiques des volumes horaires
- **VHT** (Volume Horaire Total) : Défini manuellement
- **TPE** (Travail Personnel Étudiant) : 50% du VHT (ou 8/20 selon configuration)
- **VHP** (Volume Horaire Présentiel) : VHT - TPE
- **Répartition VHP** : CM + TP + TD = VHP

### 4. Modes d'affichage
- **Mode "All"** : Affiche le résumé complet du programme
- **Mode "Résumé"** : Affiche uniquement les UE/EC du semestre sélectionné

## Endpoints API

### Référentiel (Principal)
```
GET /api/referentiel/programme/{id}/all                    - Référentiel complet
GET /api/referentiel/programme/{id}/semestre/{semestreId} - Référentiel par semestre
GET /api/referentiel/programme/{id}/ue/{ueId}/ecs         - ECs d'une UE
GET /api/referentiel/programme/{id}/professeurs           - Professeurs affectés
POST /api/referentiel/ue/{id}/calculate-volumes           - Calcul volumes UE
POST /api/referentiel/ec/{id}/calculate-volumes           - Calcul volumes EC
```

### Programmes
```
GET /api/programmes                   - Liste tous les programmes
POST /api/programmes/add              - Créer un programme
PUT /api/programmes/update/{id}       - Modifier un programme
DELETE /api/programmes/delete/{id}    - Supprimer un programme
GET /api/programmes/filiere/{id}      - Programmes par filière
```

### UE (Unités d'Enseignement)
```
GET /api/ues                                      - Liste toutes les UE
POST /api/ues/add                                 - Créer une UE
PUT /api/ues/update/{id}                          - Modifier une UE
DELETE /api/ues/delete/{id}                       - Supprimer une UE
GET /api/ues/programme/{id}/semestre/{semestreId} - UE par programme et semestre
```

### EC (Éléments Constitutifs)
```
GET /api/ecs                    - Liste tous les EC
POST /api/ecs/add               - Créer un EC
PUT /api/ecs/update/{id}        - Modifier un EC
DELETE /api/ecs/delete/{id}     - Supprimer un EC
GET /api/ecs/ue/{id}            - EC par UE
GET /api/ecs/professeur/{id}    - EC par professeur
```

### Professeurs
```
GET /api/professeurs                    - Liste tous les professeurs
POST /api/professeurs/add               - Créer un professeur
PUT /api/professeurs/update/{id}        - Modifier un professeur
DELETE /api/professeurs/delete/{id}     - Supprimer un professeur
GET /api/professeurs/specialite?spec=X  - Professeurs par spécialité
```

### Semestres
```
GET /api/semestres                  - Liste tous les semestres
POST /api/semestres/add             - Créer un semestre
PUT /api/semestres/update/{id}      - Modifier un semestre
DELETE /api/semestres/delete/{id}   - Supprimer un semestre
GET /api/semestres/annee/{annee}    - Semestres par année
```

## Règles métier

1. **UE limitée à 3 ECs maximum**
2. **Codes UE/EC générés automatiquement** si non fournis
3. **Calculs automatiques des volumes** basés sur le VHT
4. **Validation de la répartition VHP** (CM + TP + TD = VHP)
5. **Filtrage par semestre** pour l'affichage contextuel
6. **Visibilité des professeurs** limitée aux affectations programme

## Architecture technique

- **Entities** : JPA avec relations bidirectionnelles
- **DTOs** : Transfer objects avec validation
- **Repositories** : JPA repositories avec requêtes métier
- **Services** : Logique métier avec injection de dépendances
- **Controllers** : REST API avec gestion d'erreurs
- **Mappers** : Conversion Entity ↔ DTO
- **Services utilitaires** :
  - `CodeGeneratorService` : Génération automatique de codes
  - `VolumeCalculatorService` : Calculs des volumes horaires

## Tests

Les tests unitaires valident :
- Génération correcte des codes UE/EC
- Calculs précis des volumes horaires
- Validation des règles métier
- Formats des codes selon les spécifications

## Utilisation

1. **Créer un programme** avec filière et classe associées
2. **Affecter des professeurs** au programme
3. **Créer des semestres** pour l'année académique
4. **Ajouter des UE** avec génération automatique de code
5. **Ajouter des EC** (max 3 par UE) avec calculs automatiques
6. **Consulter le référentiel** en mode complet ou par semestre