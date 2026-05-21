package com.maintenance.industrielle.controller;

import com.maintenance.industrielle.dto.HistoriqueDto;
import com.maintenance.industrielle.service.HistoriqueService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * API historique maintenance (requête SQL n°6).
 * Paramètre optionnel codeMachine pour filtrer par machine.
 */
@RestController
@RequestMapping("/api/historique")
public class HistoriqueController {

    private final HistoriqueService historiqueService;

    public HistoriqueController(HistoriqueService historiqueService) {
        this.historiqueService = historiqueService;
    }

    /** Ex. /api/historique?codeMachine=MCH-001 ou sans paramètre pour tout l'historique. */
    @GetMapping
    public List<HistoriqueDto> getHistorique(@RequestParam(required = false) String codeMachine) {
        return historiqueService.findHistorique(codeMachine);
    }
}
