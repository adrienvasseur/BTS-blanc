package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

/** Indice global de qualité de l'air : 1 = Bon ... 5 = Très mauvais. */
public class AirMain {

    @Json(name = "aqi")
    private int aqi;

    public int getAqi() { return aqi; }
}
