package com.maintenance.industrielle.api;

import com.maintenance.industrielle.model.ClotureInterventionRequest;
import com.maintenance.industrielle.model.HistoriqueMaintenance;
import com.maintenance.industrielle.model.Intervention;
import com.maintenance.industrielle.model.Machine;
import com.maintenance.industrielle.model.Panne;
import com.maintenance.industrielle.model.PanneRequest;
import com.maintenance.industrielle.model.Technicien;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * Contrat de l'API REST : chaque méthode correspond à un endpoint du backend.
 * Les annotations @GET/@POST définissent l'URL relative à ApiClient.BASE_URL.
 */
public interface MaintenanceApi {

    /** GET /api/machines — liste des machines */
    @GET("machines")
    Call<List<Machine>> getMachines();

    /** GET /api/pannes — pannes ouvertes ou en cours */
    @GET("pannes")
    Call<List<Panne>> getPannesOuvertes();

    /** POST /api/pannes — signalement d'une nouvelle panne */
    @POST("pannes")
    Call<Panne> signalerPanne(@Body PanneRequest request);

    /** GET /api/interventions/planning — interventions à venir */
    @GET("interventions/planning")
    Call<List<Intervention>> getPlanning();

    /** GET /api/interventions/{id}/techniciens — équipe assignée */
    @GET("interventions/{id}/techniciens")
    Call<List<Technicien>> getTechniciensAssignes(@Path("id") int interventionId);

    /** POST /api/interventions/{id}/cloturer — fin d'intervention + historique */
    @POST("interventions/{id}/cloturer")
    Call<Intervention> cloturerIntervention(@Path("id") int interventionId,
                                            @Body ClotureInterventionRequest request);

    /** GET /api/historique?codeMachine= — journal (filtre optionnel) */
    @GET("historique")
    Call<List<HistoriqueMaintenance>> getHistorique(@Query("codeMachine") String codeMachine);
}
