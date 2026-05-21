package com.maintenance.industrielle.entity;

import com.maintenance.industrielle.enums.RoleAssignation;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Table d'association N-N entre interventions et techniciens (clé primaire composée). */
@Entity
@Table(name = "intervention_techniciens")
public class InterventionTechnicien {

    @EmbeddedId
    private InterventionTechnicienId id = new InterventionTechnicienId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("interventionId")
    @JoinColumn(name = "intervention_id")
    private Intervention intervention;

    @ManyToOne(fetch = FetchType.EAGER)
    @MapsId("technicienId")
    @JoinColumn(name = "technicien_id")
    private Technicien technicien;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_assignation", nullable = false)
    private RoleAssignation roleAssignation = RoleAssignation.assistant;

    @Column(name = "date_affectation", insertable = false, updatable = false)
    private LocalDateTime dateAffectation;

    public InterventionTechnicienId getId() { return id; }
    public void setId(InterventionTechnicienId id) { this.id = id; }
    public Intervention getIntervention() { return intervention; }
    public void setIntervention(Intervention intervention) { this.intervention = intervention; }
    public Technicien getTechnicien() { return technicien; }
    public void setTechnicien(Technicien technicien) { this.technicien = technicien; }
    public RoleAssignation getRoleAssignation() { return roleAssignation; }
    public void setRoleAssignation(RoleAssignation roleAssignation) { this.roleAssignation = roleAssignation; }
    public LocalDateTime getDateAffectation() { return dateAffectation; }
    public void setDateAffectation(LocalDateTime dateAffectation) { this.dateAffectation = dateAffectation; }
}
