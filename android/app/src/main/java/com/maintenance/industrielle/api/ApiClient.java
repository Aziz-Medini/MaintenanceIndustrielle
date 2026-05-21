package com.maintenance.industrielle.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Client HTTP singleton : configure Retrofit pour appeler le backend Spring Boot.
 * L'application Android ne se connecte jamais directement à MySQL.
 */
public final class ApiClient {

    // 10.0.2.2 = adresse spéciale de l'émulateur pour joindre localhost du PC (port 8080)
    private static final String BASE_URL = "http://10.0.2.2:8081/api/";

    private static MaintenanceApi api;

    private ApiClient() {}

    /** Retourne l'interface Retrofit (créée une seule fois). */
    public static MaintenanceApi getApi() {
        if (api == null) {
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create()) // JSON ↔ objets Java
                    .build();
            api = retrofit.create(MaintenanceApi.class);
        }
        return api;
    }
}
