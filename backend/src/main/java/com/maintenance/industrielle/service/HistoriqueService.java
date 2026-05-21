package com.maintenance.industrielle.service;

import com.maintenance.industrielle.dto.HistoriqueDto;
import com.maintenance.industrielle.entity.HistoriqueMaintenance;
import com.maintenance.industrielle.repository.HistoriqueRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service historique : journal des actions de maintenance terminées.
 * Équivalent de la requête SQL n°6 (vue v_historique_maintenance).
 */
@Service
public class HistoriqueService {

    private final HistoriqueRepository historiqueRepository;

    public HistoriqueService(HistoriqueRepository historiqueRepository) {
        this.historiqueRepository = historiqueRepository;
    }

    /**
     * Retourne l'historique, éventuellement filtré par code machine.
     * @param codeMachine ex. "MCH-001" ou null pour tout afficher
     */
    public List<HistoriqueDto> findHistorique(String codeMachine) {
        // Normalisation : chaîne vide → pas de filtre
        String filter = (codeMachine == null || codeMachine.isBlank()) ? null : codeMachine.trim();
        return historiqueRepository.findHistorique(filter).stream()
                .map(this::toDto)
                .toList();
    }

    /**
     * Transforme l'entité JPA (tables liées) en DTO JSON pour l'application Android.
     */
    private HistoriqueDto toDto(HistoriqueMaintenance h) {
        String technicien = null;
        if (h.getTechnicien() != null) {
            technicien = h.getTechnicien().getPrenom() + " " + h.getTechnicien().getNom();
        }
        return new HistoriqueDto(
                h.getId(),
                h.getDateAction(),
                h.getMachine().getCodeMachine(),
                h.getMachine().getNom(),
                h.getIntervention().getTitre(),
                h.getIntervention().getTypeIntervention().name(),
                technicien,
                h.getAction(),
                h.getCommentaire()
        );
    }
}
