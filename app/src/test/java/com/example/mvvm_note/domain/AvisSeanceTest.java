package com.example.mvvm_note.domain;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tests JVM purs : aucune classe Android, aucun émulateur. */
public class AvisSeanceTest {

    @Test
    public void terre_airBon_temp6_maintenue() {
        assertTrue(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 1, 6.0));
    }

    @Test
    public void terre_airCorrect_temp5_exactementAuSeuil_maintenue() {
        assertTrue(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 2, 5.0));
    }

    @Test
    public void terre_temp4_5_annulee() {
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 1, 4.5));
    }

    @Test
    public void eau_tempEntre5Et10_annulee() {
        // 8 °C : suffisant pour la terre, pas pour l'eau
        assertTrue(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 1, 8.0));
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.EAU, 1, 8.0));
    }

    @Test
    public void eau_airCorrect_temp10_exactementAuSeuil_maintenue() {
        assertTrue(AvisSeance.estMaintenue(AvisSeance.Type.EAU, 2, 10.0));
    }

    @Test
    public void airModere_seanceAnnulee_quelQueSoitLeType() {
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 3, 20.0));
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.EAU, 3, 20.0));
    }

    @Test
    public void airTresMauvais_seanceAnnulee() {
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.EAU, 5, 20.0));
    }

    @Test
    public void aqiInvalide_seanceAnnulee() {
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 0, 20.0));
        assertFalse(AvisSeance.estMaintenue(AvisSeance.Type.TERRE, 42, 20.0));
    }
}
