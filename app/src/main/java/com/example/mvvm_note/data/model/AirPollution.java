package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

import java.util.List;

/**
 * Racine de la réponse de l'endpoint air_pollution :
 * { "list": [ { "main": {...}, "components": {...} } ] }
 */
public class AirPollution {

    @Json(name = "list")
    private List<AirPollutionItem> liste;      // tableau JSON -> List

    // "list" est un tableau : on prend le premier élément (mesure actuelle)
    public AirPollutionItem getMesure() {
        return (liste == null || liste.isEmpty()) ? null : liste.get(0);
    }
}
