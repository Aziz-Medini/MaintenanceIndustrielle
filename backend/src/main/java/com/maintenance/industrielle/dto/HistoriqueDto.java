package com.maintenance.industrielle.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * DTO (Data Transfer Object) : format JSON envoyé à l'application Android.
 * Représente une ligne enrichie de l'historique (équivalent vue v_historique_maintenance).
 */
public class HistoriqueDto {
    /** Format de date lisible par Gson côté mobile */
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private int id;
    private String dateAction;
    private String codeMachine;
    private String nomMachine;
    private String interventionTitre;
    private String typeIntervention;
    private String technicien;
    private String action;
    private String commentaire;

    public HistoriqueDto(int id, LocalDateTime dateAction, String codeMachine, String nomMachine,
                         String interventionTitre, String typeIntervention, String technicien,
                         String action, String commentaire) {
        this.id = id;
        this.dateAction = dateAction != null ? dateAction.format(FMT) : null;
        this.codeMachine = codeMachine;
        this.nomMachine = nomMachine;
        this.interventionTitre = interventionTitre;
        this.typeIntervention = typeIntervention;
        this.technicien = technicien;
        this.action = action;
        this.commentaire = commentaire;
    }

    // Getters utilisés par Jackson pour produire le JSON de réponse
    public int getId() { return id; }
    public String getDateAction() { return dateAction; }
    public String getCodeMachine() { return codeMachine; }
    public String getNomMachine() { return nomMachine; }
    public String getInterventionTitre() { return interventionTitre; }
    public String getTypeIntervention() { return typeIntervention; }
    public String getTechnicien() { return technicien; }
    public String getAction() { return action; }
    public String getCommentaire() { return commentaire; }
}
