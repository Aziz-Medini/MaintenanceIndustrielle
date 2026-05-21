package com.maintenance.industrielle.entity;

import com.maintenance.industrielle.enums.StatutMachine;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entité JPA : mapping objet Java ↔ table MySQL "machines".
 * Hibernate génère les requêtes SQL à partir de cette classe.
 */
@Entity
@Table(name = "machines")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "code_machine", nullable = false, unique = true, length = 30)
    private String codeMachine;

    @Column(nullable = false, length = 120)
    private String nom;

    @Column(name = "type_machine", length = 80)
    private String typeMachine;

    @Column(length = 120)
    private String emplacement;

    @Column(name = "date_mise_service")
    private LocalDate dateMiseService;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutMachine statut = StatutMachine.operationnelle;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodeMachine() { return codeMachine; }
    public void setCodeMachine(String codeMachine) { this.codeMachine = codeMachine; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTypeMachine() { return typeMachine; }
    public void setTypeMachine(String typeMachine) { this.typeMachine = typeMachine; }
    public String getEmplacement() { return emplacement; }
    public void setEmplacement(String emplacement) { this.emplacement = emplacement; }
    public LocalDate getDateMiseService() { return dateMiseService; }
    public void setDateMiseService(LocalDate dateMiseService) { this.dateMiseService = dateMiseService; }
    public StatutMachine getStatut() { return statut; }
    public void setStatut(StatutMachine statut) { this.statut = statut; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
