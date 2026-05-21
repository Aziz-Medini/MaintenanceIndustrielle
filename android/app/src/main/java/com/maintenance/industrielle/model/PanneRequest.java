package com.maintenance.industrielle.model;

/** Corps JSON pour POST /pannes */
public class PanneRequest {
    private int machineId;
    private String titre;
    private String description;
    private String gravite;
    private String signalePar;

    public PanneRequest(int machineId, String titre, String description, String gravite, String signalePar) {
        this.machineId = machineId;
        this.titre = titre;
        this.description = description;
        this.gravite = gravite;
        this.signalePar = signalePar;
    }

    public int getMachineId() { return machineId; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public String getGravite() { return gravite; }
    public String getSignalePar() { return signalePar; }
}
