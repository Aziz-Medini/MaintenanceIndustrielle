package com.maintenance.industrielle.model;

public class Panne {
    private int id;
    private int machineId;
    private String codeMachine;
    private String machine;
    private String titre;
    private String description;
    private String gravite;
    private String statut;
    private String dateSignalement;
    private String signalePar;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }

    public String getCodeMachine() { return codeMachine; }
    public void setCodeMachine(String codeMachine) { this.codeMachine = codeMachine; }

    public String getMachine() { return machine; }
    public void setMachine(String machine) { this.machine = machine; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getGravite() { return gravite; }
    public void setGravite(String gravite) { this.gravite = gravite; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getDateSignalement() { return dateSignalement; }
    public void setDateSignalement(String dateSignalement) { this.dateSignalement = dateSignalement; }

    public String getSignalePar() { return signalePar; }
    public void setSignalePar(String signalePar) { this.signalePar = signalePar; }
}
