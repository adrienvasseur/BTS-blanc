package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

/**
 * Un élément de la liste renvoyée par air_pollution.
 * Contient l'indice global (main) et les concentrations (components).
 */
public class AirPollutionItem {

    @Json(name = "main")
    private AirMain main;              // objet JSON -> classe Java

    @Json(name = "components")
    private AirComponents components;  // objet JSON -> classe Java

    public AirMain getMain() { return main; }

    public AirComponents getComponents() { return components; }
}
