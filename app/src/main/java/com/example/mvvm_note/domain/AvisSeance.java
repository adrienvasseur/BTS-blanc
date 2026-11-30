package com.example.mvvm_note.domain;

/**
 * Règle de maintien des séances de l'animateur :
 * - air acceptable (Bon ou Correct) obligatoire pour les deux types ;
 * - terre : température >= 5 °C ; eau : température >= 10 °C.
 *
 * Classe pure Java, sans aucune dépendance Android :
 * testable sur la JVM avec JUnit, sans lancer l'application.
 */
public final class AvisSeance {

    public enum Type { TERRE, EAU }

    private static final double TEMP_MIN_TERRE = 5.0;
    private static final double TEMP_MIN_EAU = 10.0;

    private AvisSeance() { }   // classe utilitaire : pas d'instance

    /** @return true si la séance peut être maintenue. */
    public static boolean estMaintenue(Type type, int aqi, double temperature) {
        IndiceAir indice = IndiceAir.depuisAqi(aqi);
        if (indice == null || !indice.estAcceptable()) return false;

        double tempMin = (type == Type.EAU) ? TEMP_MIN_EAU : TEMP_MIN_TERRE;
        return temperature >= tempMin;
    }
}
