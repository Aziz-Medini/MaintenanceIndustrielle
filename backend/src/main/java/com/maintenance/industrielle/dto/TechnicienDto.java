package com.maintenance.industrielle.dto;

import com.maintenance.industrielle.entity.InterventionTechnicien;

/** DTO technicien avec rôle d'affectation (responsable / assistant). */
public class TechnicienDto {
    private int id;
    private String matricule;
    private String nomComplet;
    private String roleAssignation;

    public static TechnicienDto from(InterventionTechnicien it) {
        TechnicienDto dto = new TechnicienDto();
        dto.id = it.getTechnicien().getId();
        dto.matricule = it.getTechnicien().getMatricule();
        dto.nomComplet = it.getTechnicien().getPrenom() + " " + it.getTechnicien().getNom();
        dto.roleAssignation = it.getRoleAssignation().name();
        return dto;
    }

    public int getId() { return id; }
    public String getMatricule() { return matricule; }
    public String getNomComplet() { return nomComplet; }
    public String getRoleAssignation() { return roleAssignation; }
}
