package com.ecole.scolaire.services;

import org.springframework.stereotype.Service;

@Service
public class CodeGeneratorService {

    /**
     * Génère le code UE automatiquement
     * Format: 3 lettres majuscules (initiales) + 4 caractères (X=année, Y=semestre, Z=position)
     * Exemple: ABC1234 pour initiales ABC, année 1, semestre 2, position 34
     */
    public String generateUECode(String initiales, Integer annee, Integer semestre, Integer position) {
        if (initiales == null || initiales.length() < 3) {
            throw new IllegalArgumentException("Les initiales doivent contenir au moins 3 caractères");
        }
        
        // Prendre les 3 premières lettres et les convertir en majuscules
        String prefix = initiales.substring(0, 3).toUpperCase();
        
        // Formater année (1 chiffre), semestre (1 chiffre), position (2 chiffres)
        String suffix = String.format("%d%d%02d", annee % 10, semestre % 10, position % 100);
        
        return prefix + suffix;
    }

    /**
     * Génère le code EC automatiquement
     * Format: position (1 chiffre) + code UE
     * Exemple: 1ABC1234 pour position 1 et UE ABC1234
     */
    public String generateECCode(String codeUE, Integer position) {
        if (codeUE == null || codeUE.isEmpty()) {
            throw new IllegalArgumentException("Le code UE ne peut pas être vide");
        }
        
        if (position == null || position < 1 || position > 3) {
            throw new IllegalArgumentException("La position doit être entre 1 et 3");
        }
        
        return position + codeUE;
    }

    /**
     * Extrait les initiales d'un libellé
     * Prend la première lettre de chaque mot (max 3)
     */
    public String extractInitials(String libelle) {
        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Le libellé ne peut pas être vide");
        }
        
        String[] words = libelle.trim().split("\\s+");
        StringBuilder initials = new StringBuilder();
        
        for (int i = 0; i < Math.min(words.length, 3); i++) {
            if (!words[i].isEmpty()) {
                initials.append(words[i].charAt(0));
            }
        }
        
        // Compléter avec des X si nécessaire
        while (initials.length() < 3) {
            initials.append("X");
        }
        
        return initials.toString().toUpperCase();
    }
}