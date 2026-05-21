package com.maintenance.industrielle.entity;

import com.maintenance.industrielle.enums.GravitePanne;
import com.maintenance.industrielle.enums.StatutPanne;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/** Entité panne : signalement lié à une machine (@ManyToOne). */
@Entity
@Table(name = "pannes")
public class Panne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "machine_id", nullable = false)
    private Machine machine;

    @Column(nullable = false, length = 150)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GravitePanne gravite = GravitePanne.moyenne;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutPanne statut = StatutPanne.ouverte;

    @Column(name = "date_signalement")
    private LocalDateTime dateSignalement;

    @Column(name = "date_resolution")
    private LocalDateTime dateResolution;

    @Column(name = "signale_par", length = 80)
    private String signalePar;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public GravitePanne getGravite() { return gravite; }
    public void setGravite(GravitePanne gravite) { this.gravite = gravite; }
    public StatutPanne getStatut() { return statut; }
    public void setStatut(StatutPanne statut) { this.statut = statut; }
    public LocalDateTime getDateSignalement() { return dateSignalement; }
    public void setDateSignalement(LocalDateTime dateSignalement) { this.dateSignalement = dateSignalement; }
    public LocalDateTime getDateResolution() { return dateResolution; }
    public void setDateResolution(LocalDateTime dateResolution) { this.dateResolution = dateResolution; }
    public String getSignalePar() { return signalePar; }
    public void setSignalePar(String signalePar) { this.signalePar = signalePar; }
}
