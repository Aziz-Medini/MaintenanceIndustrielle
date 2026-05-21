package com.maintenance.industrielle.model;

public class Intervention {
    private int id;
    private int machineId;
    private Integer panneId;
    private String codeMachine;
    private String machine;
    private String typeIntervention;
    private String titre;
    private String description;
    private String datePlanifiee;
    private String statut;
    private String priorite;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMachineId() { return machineId; }
    public void setMachineId(int machineId) { this.machineId = machineId; }

    public Integer getPanneId() { return panneId; }
    public void setPanneId(Integer panneId) { this.panneId = panneId; }

    public String getCodeMachine() { return codeMachine; }
    public void setCodeMachine(String codeMachine) { this.codeMachine = codeMachine; }

    public String getMachine() { return machine; }
    public void setMachine(String machine) { this.machine = machine; }

    public String getTypeIntervention() { return typeIntervention; }
    public void setTypeIntervention(String typeIntervention) { this.typeIntervention = typeIntervention; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDatePlanifiee() { return datePlanifiee; }
    public void setDatePlanifiee(String datePlanifiee) { this.datePlanifiee = datePlanifiee; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getPriorite() { return priorite; }
    public void setPriorite(String priorite) { this.priorite = priorite; }
}
