package com.maintenance.industrielle.model;

/** Modèle mobile : miroir du JSON renvoyé par HistoriqueDto (backend). */
public class HistoriqueMaintenance {
    private int id;
    private String dateAction;
    private String codeMachine;
    private String nomMachine;
    private String interventionTitre;
    private String typeIntervention;
    private String technicien;
    private String action;
    private String commentaire;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDateAction() { return dateAction; }
    public void setDateAction(String dateAction) { this.dateAction = dateAction; }

    public String getCodeMachine() { return codeMachine; }
    public void setCodeMachine(String codeMachine) { this.codeMachine = codeMachine; }

    public String getNomMachine() { return nomMachine; }
    public void setNomMachine(String nomMachine) { this.nomMachine = nomMachine; }

    public String getInterventionTitre() { return interventionTitre; }
    public void setInterventionTitre(String interventionTitre) { this.interventionTitre = interventionTitre; }

    public String getTypeIntervention() { return typeIntervention; }
    public void setTypeIntervention(String typeIntervention) { this.typeIntervention = typeIntervention; }

    public String getTechnicien() { return technicien; }
    public void setTechnicien(String technicien) { this.technicien = technicien; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
