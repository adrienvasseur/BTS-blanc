package com.example.mvvm_note.domain;

/** Indice de qualité de l'air OpenWeather (1 à 5) et son libellé en français. */
public enum IndiceAir {

    BON(1, "Bon"),
    CORRECT(2, "Correct"),
    MODERE(3, "Modéré"),
    MEDIOCRE(4, "Médiocre"),
    TRES_MAUVAIS(5, "Très mauvais");

    private final int aqi;
    private final String libelle;

    IndiceAir(int aqi, String libelle) {
        this.aqi = aqi;
        this.libelle = libelle;
    }

    public String getLibelle() { return libelle; }

    /** Air acceptable pour une séance : Bon ou Correct. */
    public boolean estAcceptable() {
        return this == BON || this == CORRECT;
    }

    /** Traduit l'entier reçu de l'API en enum ; null si valeur inconnue. */
    public static IndiceAir depuisAqi(int aqi) {
        for (IndiceAir indice : values()) {
            if (indice.aqi == aqi) return indice;
        }
        return null;
    }
}
