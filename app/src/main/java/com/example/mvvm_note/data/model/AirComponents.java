package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

/** Concentrations des polluants, en µg/m³. */
public class AirComponents {

    @Json(name = "pm2_5")
    private double pm25;   // nom JSON : pm2_5 (avec un underscore)

    public double getPm25() { return pm25; }
}
