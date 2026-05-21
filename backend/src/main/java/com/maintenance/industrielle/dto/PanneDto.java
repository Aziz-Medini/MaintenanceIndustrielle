package com.maintenance.industrielle.dto;

import com.maintenance.industrielle.entity.Panne;
import java.time.format.DateTimeFormatter;

/** DTO de sortie : panne + infos machine pour l'affichage mobile. */
public class PanneDto {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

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

    /** Conversion Entity JPA → objet JSON (enrichit avec codeMachine, nom machine). */
    public static PanneDto from(Panne p) {
        PanneDto dto = new PanneDto();
        dto.id = p.getId();
        dto.machineId = p.getMachine().getId();
        dto.codeMachine = p.getMachine().getCodeMachine();
        dto.machine = p.getMachine().getNom();
        dto.titre = p.getTitre();
        dto.description = p.getDescription();
        dto.gravite = p.getGravite().name();
        dto.statut = p.getStatut().name();
        if (p.getDateSignalement() != null) {
            dto.dateSignalement = p.getDateSignalement().format(FMT);
        }
        dto.signalePar = p.getSignalePar();
        return dto;
    }

    public int getId() { return id; }
    public int getMachineId() { return machineId; }
    public String getCodeMachine() { return codeMachine; }
    public String getMachine() { return machine; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public String getGravite() { return gravite; }
    public String getStatut() { return statut; }
    public String getDateSignalement() { return dateSignalement; }
    public String getSignalePar() { return signalePar; }
}
