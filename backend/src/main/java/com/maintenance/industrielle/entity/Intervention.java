package com.maintenance.industrielle.entity;

import com.maintenance.industrielle.enums.PrioriteIntervention;
import com.maintenance.industrielle.enums.StatutIntervention;
import com.maintenance.industrielle.enums.TypeIntervention;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Entité intervention planifiée ; peut référencer une panne corrective. */
@Entity
@Table(name = "interventions")
public class Intervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "machine_id", nullable = false)
    private Machine machine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "panne_id")
    private Panne panne;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_intervention", nullable = false)
    private TypeIntervention typeIntervention;

    @Column(nullable = false, length = 150)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "date_planifiee", nullable = false)
    private LocalDateTime datePlanifiee;

    @Column(name = "date_debut")
    private LocalDateTime dateDebut;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutIntervention statut = StatutIntervention.planifiee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PrioriteIntervention priorite = PrioriteIntervention.normale;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }
    public Panne getPanne() { return panne; }
    public void setPanne(Panne panne) { this.panne = panne; }
    public TypeIntervention getTypeIntervention() { return typeIntervention; }
    public void setTypeIntervention(TypeIntervention typeIntervention) { this.typeIntervention = typeIntervention; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDatePlanifiee() { return datePlanifiee; }
    public void setDatePlanifiee(LocalDateTime datePlanifiee) { this.datePlanifiee = datePlanifiee; }
    public LocalDateTime getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDateTime dateDebut) { this.dateDebut = dateDebut; }
    public LocalDateTime getDateFin() { return dateFin; }
    public void setDateFin(LocalDateTime dateFin) { this.dateFin = dateFin; }
    public StatutIntervention getStatut() { return statut; }
    public void setStatut(StatutIntervention statut) { this.statut = statut; }
    public PrioriteIntervention getPriorite() { return priorite; }
    public void setPriorite(PrioriteIntervention priorite) { this.priorite = priorite; }
}
