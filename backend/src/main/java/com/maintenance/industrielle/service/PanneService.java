package com.maintenance.industrielle.service;

import com.maintenance.industrielle.dto.PanneDto;
import com.maintenance.industrielle.dto.PanneRequest;
import com.maintenance.industrielle.entity.Machine;
import com.maintenance.industrielle.entity.Panne;
import com.maintenance.industrielle.enums.GravitePanne;
import com.maintenance.industrielle.enums.StatutMachine;
import com.maintenance.industrielle.enums.StatutPanne;
import com.maintenance.industrielle.repository.MachineRepository;
import com.maintenance.industrielle.repository.PanneRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

/**
 * Gestion des pannes : liste des pannes actives et signalement.
 * @Transactional garantit que panne + machine sont mises à jour ensemble.
 */
@Service
public class PanneService {

    private final PanneRepository panneRepository;
    private final MachineRepository machineRepository;

    public PanneService(PanneRepository panneRepository, MachineRepository machineRepository) {
        this.panneRepository = panneRepository;
        this.machineRepository = machineRepository;
    }

    /** Pannes dont le statut est ouverte ou en_cours (équivalent requête SQL n°3). */
    public List<PanneDto> findOuvertes() {
        return panneRepository.findByStatutInOrderByDateSignalementDesc(
                List.of(StatutPanne.ouverte, StatutPanne.en_cours)
        ).stream().map(PanneDto::from).toList();
    }

    /**
     * Signale une nouvelle panne : INSERT panne + machine passe en statut en_panne.
     * Équivalent requête SQL n°2 du fichier requetes.sql.
     */
    @Transactional
    public PanneDto signaler(PanneRequest request) {
        Machine machine = machineRepository.findById(request.getMachineId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Machine introuvable"));

        // Création de l'entité JPA (sera convertie en INSERT SQL par Hibernate)
        Panne panne = new Panne();
        panne.setMachine(machine);
        panne.setTitre(request.getTitre());
        panne.setDescription(request.getDescription());
        panne.setGravite(GravitePanne.valueOf(request.getGravite()));
        panne.setSignalePar(request.getSignalePar());
        panne.setStatut(StatutPanne.ouverte);
        panne.setDateSignalement(java.time.LocalDateTime.now());

        panne = panneRepository.save(panne);

        // Mise à jour du statut machine (UPDATE machines SET statut = 'en_panne')
        machine.setStatut(StatutMachine.en_panne);
        machineRepository.save(machine);

        return PanneDto.from(panne);
    }
}
