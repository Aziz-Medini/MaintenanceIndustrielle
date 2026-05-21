package com.maintenance.industrielle.model;

public class Technicien {
    private int id;
    private String matricule;
    private String nomComplet;
    private String roleAssignation;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNomComplet() { return nomComplet; }
    public void setNomComplet(String nomComplet) { this.nomComplet = nomComplet; }

    public String getRoleAssignation() { return roleAssignation; }
    public void setRoleAssignation(String roleAssignation) { this.roleAssignation = roleAssignation; }
}
