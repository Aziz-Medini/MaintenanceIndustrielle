package com.maintenance.industrielle.dto;

/** DTO d'entrée : données JSON envoyées par Android lors du POST /api/pannes. */
public class PanneRequest {
    private int machineId;
    private String titre;
    private String description;
    private String gravite;
    private String signalePar;

    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getGravite() { return gravite; }
    public void setGravite(String gravite) { this.gravite = gravite; }
    public String getSignalePar() { return signalePar; }
    public void setSignalePar(String signalePar) { this.signalePar = signalePar; }
}
