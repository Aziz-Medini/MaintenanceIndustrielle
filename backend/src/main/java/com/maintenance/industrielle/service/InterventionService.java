package com.maintenance.industrielle.service;

import com.maintenance.industrielle.dto.ClotureInterventionRequest;
import com.maintenance.industrielle.dto.InterventionDto;
import com.maintenance.industrielle.dto.TechnicienDto;
import com.maintenance.industrielle.entity.HistoriqueMaintenance;
import com.maintenance.industrielle.entity.Intervention;
import com.maintenance.industrielle.entity.Machine;
import com.maintenance.industrielle.entity.Panne;
import com.maintenance.industrielle.entity.Technicien;
import com.maintenance.industrielle.enums.StatutIntervention;
import com.maintenance.industrielle.enums.StatutMachine;
import com.maintenance.industrielle.enums.StatutPanne;
import com.maintenance.industrielle.repository.HistoriqueRepository;
import com.maintenance.industrielle.repository.InterventionRepository;
import com.maintenance.industrielle.repository.InterventionTechnicienRepository;
import com.maintenance.industrielle.repository.MachineRepository;
import com.maintenance.industrielle.repository.PanneRepository;
import com.maintenance.industrielle.repository.TechnicienRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Service interventions : planning, affectation techniciens, clôture.
 * La méthode cloturer() implémente la transaction SQL n°7 (requetes.sql).
 */
@Service
public class InterventionService {

    private final InterventionRepository interventionRepository;
    private final InterventionTechnicienRepository interventionTechnicienRepository;
    private final PanneRepository panneRepository;
    private final MachineRepository machineRepository;
    private final HistoriqueRepository historiqueRepository;
    private final TechnicienRepository technicienRepository;

    public InterventionService(InterventionRepository interventionRepository,
                               InterventionTechnicienRepository interventionTechnicienRepository,
                               PanneRepository panneRepository,
                               MachineRepository machineRepository,
                               HistoriqueRepository historiqueRepository,
                               TechnicienRepository technicienRepository) {
        this.interventionRepository = interventionRepository;
        this.interventionTechnicienRepository = interventionTechnicienRepository;
        this.panneRepository = panneRepository;
        this.machineRepository = machineRepository;
        this.historiqueRepository = historiqueRepository;
        this.technicienRepository = technicienRepository;
    }

    /** Interventions planifiées ou en cours, à partir d'aujourd'hui (requête SQL n°4). */
    public List<InterventionDto> getPlanning() {
        LocalDateTime depuis = LocalDate.now().atStartOfDay();
        return interventionRepository.findPlanning(
                List.of(StatutIntervention.planifiee, StatutIntervention.en_cours),
                depuis
        ).stream().map(InterventionDto::from).toList();
    }

    /** Techniciens liés à une intervention via la table intervention_techniciens (SQL n°5). */
    public List<TechnicienDto> getTechniciensAssignes(int interventionId) {
        return interventionTechnicienRepository.findByInterventionId(interventionId)
                .stream()
                .map(TechnicienDto::from)
                .toList();
    }

    /**
     * Clôture une intervention en une seule transaction atomique :
     * 1) intervention → terminee
     * 2) panne liée → resolue (si présente)
     * 3) machine → operationnelle
     * 4) insertion dans historique_maintenance
     */
    @Transactional
    public InterventionDto cloturer(int id, ClotureInterventionRequest request) {
        Intervention intervention = interventionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Intervention introuvable"));

        if (intervention.getStatut() == StatutIntervention.terminee) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Intervention déjà terminée");
        }

        LocalDateTime now = LocalDateTime.now();
        intervention.setStatut(StatutIntervention.terminee);
        intervention.setDateFin(now);

        // Résolution de la panne associée (corrective)
        Panne panne = intervention.getPanne();
        if (panne != null) {
            panne.setStatut(StatutPanne.resolue);
            panne.setDateResolution(now);
            panneRepository.save(panne);
        }

        // Remise en service de la machine
        Machine machine = intervention.getMachine();
        machine.setStatut(StatutMachine.operationnelle);
        machineRepository.save(machine);
        interventionRepository.save(intervention);

        // Technicien optionnel pour la trace dans l'historique
        Technicien technicien = null;
        if (request != null && request.getTechnicienId() != null) {
            technicien = technicienRepository.findById(request.getTechnicienId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Technicien introuvable"));
        }

        // Journalisation : action visible dans l'écran Historique Android
        HistoriqueMaintenance historique = new HistoriqueMaintenance();
        historique.setIntervention(intervention);
        historique.setMachine(machine);
        historique.setTechnicien(technicien);
        historique.setAction("Intervention terminée");
        historique.setCommentaire(request != null ? request.getCommentaire() : null);
        historiqueRepository.save(historique);

        return InterventionDto.from(intervention);
    }
}
