package com.maintenance.industrielle.dto;

import com.maintenance.industrielle.entity.Intervention;
import java.time.format.DateTimeFormatter;

/** DTO intervention : planning et retour après clôture. */
public class InterventionDto {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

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

    public static InterventionDto from(Intervention i) {
        InterventionDto dto = new InterventionDto();
        dto.id = i.getId();
        dto.machineId = i.getMachine().getId();
        dto.panneId = i.getPanne() != null ? i.getPanne().getId() : null;
        dto.codeMachine = i.getMachine().getCodeMachine();
        dto.machine = i.getMachine().getNom();
        dto.typeIntervention = i.getTypeIntervention().name();
        dto.titre = i.getTitre();
        dto.description = i.getDescription();
        dto.datePlanifiee = i.getDatePlanifiee().format(FMT);
        dto.statut = i.getStatut().name();
        dto.priorite = i.getPriorite().name();
        return dto;
    }

    public int getId() { return id; }
    public int getMachineId() { return machineId; }
    public Integer getPanneId() { return panneId; }
    public String getCodeMachine() { return codeMachine; }
    public String getMachine() { return machine; }
    public String getTypeIntervention() { return typeIntervention; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public String getDatePlanifiee() { return datePlanifiee; }
    public String getStatut() { return statut; }
    public String getPriorite() { return priorite; }
}
