package com.maintenance.industrielle.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Journal des actions terminées (table historique_maintenance).
 * Alimenté notamment lors de la clôture d'une intervention.
 */
@Entity
@Table(name = "historique_maintenance")
public class HistoriqueMaintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "intervention_id", nullable = false)
    private Intervention intervention;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "machine_id", nullable = false)
    private Machine machine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technicien_id")
    private Technicien technicien;

    @Column(nullable = false, length = 200)
    private String action;

    @Column(columnDefinition = "TEXT")
    private String commentaire;

    @Column(name = "date_action", insertable = false, updatable = false)
    private LocalDateTime dateAction;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Intervention getIntervention() { return intervention; }
    public void setIntervention(Intervention intervention) { this.intervention = intervention; }
    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }
    public Technicien getTechnicien() { return technicien; }
    public void setTechnicien(Technicien technicien) { this.technicien = technicien; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
    public LocalDateTime getDateAction() { return dateAction; }
    public void setDateAction(LocalDateTime dateAction) { this.dateAction = dateAction; }
}
