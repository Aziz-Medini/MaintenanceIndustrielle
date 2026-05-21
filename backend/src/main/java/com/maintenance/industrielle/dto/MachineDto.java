package com.maintenance.industrielle.dto;

import com.maintenance.industrielle.entity.Machine;

/** DTO machine : données affichées dans MachineListActivity (Android). */
/* transformer les entites jpa en json */
public class MachineDto {
    private int id;
    private String codeMachine;
    private String nom;
    private String typeMachine;
    private String emplacement;
    private String statut;

    public static MachineDto from(Machine m) {
        MachineDto dto = new MachineDto();
        dto.id = m.getId();
        dto.codeMachine = m.getCodeMachine();
        dto.nom = m.getNom();
        dto.typeMachine = m.getTypeMachine();
        dto.emplacement = m.getEmplacement();
        dto.statut = m.getStatut().name();
        return dto;
    }

    public int getId() {
        return id;
    }

    public String getCodeMachine() {
        return codeMachine;
    }

    public String getNom() {
        return nom;
    }

    public String getTypeMachine() {
        return typeMachine;
    }

    public String getEmplacement() {
        return emplacement;
    }

    public String getStatut() {
        return statut;
    }
}
