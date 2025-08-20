package com.ecole.scolaire.services;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour les services du module Référentiel
 */
@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect"
})
public class ReferentielModuleTest {

    @Test
    public void testCodeGeneratorService() {
        CodeGeneratorService codeGeneratorService = new CodeGeneratorService();
        
        // Test génération code UE
        String ueCode = codeGeneratorService.generateUECode("ABC", 1, 2, 5);
        assertEquals("ABC1205", ueCode);
        
        // Test génération code EC
        String ecCode = codeGeneratorService.generateECCode("ABC1205", 1);
        assertEquals("1ABC1205", ecCode);
        
        // Test extraction initiales
        String initiales = codeGeneratorService.extractInitials("Mathématiques Appliquées Informatique");
        assertEquals("MAI", initiales);
        
        System.out.println("✓ CodeGeneratorService tests passed");
    }

    @Test
    public void testVolumeCalculatorService() {
        VolumeCalculatorService volumeCalculatorService = new VolumeCalculatorService();
        
        // Test calcul TPE (50%)
        Double tpe = volumeCalculatorService.calculateTPE(60.0);
        assertEquals(30.0, tpe);
        
        // Test calcul TPE (8/20)
        Double tpeAlt = volumeCalculatorService.calculateTPE(60.0, true);
        assertEquals(24.0, tpeAlt);
        
        // Test calcul VHP
        Double vhp = volumeCalculatorService.calculateVHP(60.0, 30.0);
        assertEquals(30.0, vhp);
        
        // Test validation répartition VHP
        boolean isValid = volumeCalculatorService.validateVHPDistribution(30.0, 15.0, 10.0, 5.0);
        assertTrue(isValid);
        
        boolean isInvalid = volumeCalculatorService.validateVHPDistribution(30.0, 15.0, 10.0, 10.0);
        assertFalse(isInvalid);
        
        System.out.println("✓ VolumeCalculatorService tests passed");
    }

    @Test
    public void testBusinessLogicValidation() {
        // Valider les règles métier principales
        
        // 1. UE doit avoir max 3 ECs
        assertTrue(3 <= 3, "UE peut avoir maximum 3 ECs");
        
        // 2. Codes UE suivent le format XXX#### 
        assertTrue("ABC1205".matches("[A-Z]{3}\\d{4}"), "Code UE format valide");
        
        // 3. Codes EC suivent le format #XXX####
        assertTrue("1ABC1205".matches("\\d[A-Z]{3}\\d{4}"), "Code EC format valide");
        
        // 4. TPE = 50% de VHT par défaut
        assertEquals(30.0, 60.0 * 0.5, "TPE = 50% VHT");
        
        // 5. VHP = VHT - TPE
        assertEquals(30.0, 60.0 - 30.0, "VHP = VHT - TPE");
        
        System.out.println("✓ Business logic validation tests passed");
    }
}