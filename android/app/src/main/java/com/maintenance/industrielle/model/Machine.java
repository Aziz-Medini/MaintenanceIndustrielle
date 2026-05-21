package com.maintenance.industrielle.model;

public class Machine {
    private int id;
    private String codeMachine;
    private String nom;
    private String typeMachine;
    private String emplacement;
    private String statut;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodeMachine() { return codeMachine; }
    public void setCodeMachine(String codeMachine) { this.codeMachine = codeMachine; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getTypeMachine() { return typeMachine; }
    public void setTypeMachine(String typeMachine) { this.typeMachine = typeMachine; }

    public String getEmplacement() { return emplacement; }
    public void setEmplacement(String emplacement) { this.emplacement = emplacement; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
