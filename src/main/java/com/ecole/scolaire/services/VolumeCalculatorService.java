package com.ecole.scolaire.services;

import org.springframework.stereotype.Service;

@Service
public class VolumeCalculatorService {

    private static final double TPE_PERCENTAGE = 0.5; // 50% par défaut
    private static final double TPE_ALTERNATIVE_RATIO = 8.0 / 20.0; // 8/20 selon configuration

    /**
     * Calcule le TPE (Travail Personnel Étudiant)
     * Par défaut: 50% du VHT
     * Alternative: 8/20 du VHT selon configuration
     */
    public Double calculateTPE(Double vht, boolean useAlternativeRatio) {
        if (vht == null || vht <= 0) {
            return 0.0;
        }
        
        double ratio = useAlternativeRatio ? TPE_ALTERNATIVE_RATIO : TPE_PERCENTAGE;
        return vht * ratio;
    }

    /**
     * Calcule le TPE avec la méthode par défaut (50%)
     */
    public Double calculateTPE(Double vht) {
        return calculateTPE(vht, false);
    }

    /**
     * Calcule le VHP (Volume Horaire Présentiel)
     * VHP = VHT - TPE
     */
    public Double calculateVHP(Double vht, Double tpe) {
        if (vht == null || tpe == null) {
            return 0.0;
        }
        
        double vhp = vht - tpe;
        return Math.max(vhp, 0.0); // S'assurer que VHP >= 0
    }

    /**
     * Valide que la répartition CM + TP + TD = VHP
     */
    public boolean validateVHPDistribution(Double vhp, Double cm, Double tp, Double td) {
        if (vhp == null || cm == null || tp == null || td == null) {
            return false;
        }
        
        double total = cm + tp + td;
        double tolerance = 0.01; // Tolérance pour les erreurs d'arrondi
        
        return Math.abs(total - vhp) <= tolerance;
    }

    /**
     * Calcule les volumes totaux d'une UE à partir de ses ECs
     */
    public VolumeCalculationResult calculateUEVolumes(java.util.List<com.ecole.scolaire.entity.EC> ecs) {
        double totalVHT = 0.0;
        double totalVHP = 0.0;
        double totalTPE = 0.0;
        
        if (ecs != null) {
            for (com.ecole.scolaire.entity.EC ec : ecs) {
                totalVHT += ec.getVht() != null ? ec.getVht() : 0.0;
                totalVHP += ec.getVhp() != null ? ec.getVhp() : 0.0;
                totalTPE += ec.getTpe() != null ? ec.getTpe() : 0.0;
            }
        }
        
        return new VolumeCalculationResult(totalVHT, totalVHP, totalTPE);
    }

    /**
     * Classe pour retourner les résultats de calcul de volume
     */
    public static class VolumeCalculationResult {
        private final Double vht;
        private final Double vhp;
        private final Double tpe;

        public VolumeCalculationResult(Double vht, Double vhp, Double tpe) {
            this.vht = vht;
            this.vhp = vhp;
            this.tpe = tpe;
        }

        public Double getVht() { return vht; }
        public Double getVhp() { return vhp; }
        public Double getTpe() { return tpe; }
    }
}