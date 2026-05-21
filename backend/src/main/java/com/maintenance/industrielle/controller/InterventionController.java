package com.maintenance.industrielle.controller;

import com.maintenance.industrielle.dto.ClotureInterventionRequest;
import com.maintenance.industrielle.dto.InterventionDto;
import com.maintenance.industrielle.dto.TechnicienDto;
import com.maintenance.industrielle.service.InterventionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * API interventions : planning, techniciens assignés, clôture.
 * Correspond aux requêtes SQL n°4, n°5 et n°7.
 */
@RestController
@RequestMapping("/api/interventions")
public class InterventionController {

    private final InterventionService interventionService;

    public InterventionController(InterventionService interventionService) {
        this.interventionService = interventionService;
    }

    @GetMapping("/planning")
    public List<InterventionDto> getPlanning() {
        return interventionService.getPlanning();
    }

    @GetMapping("/{id}/techniciens")
    public List<TechnicienDto> getTechniciensAssignes(@PathVariable int id) {
        return interventionService.getTechniciensAssignes(id);
    }

    @PostMapping("/{id}/cloturer")
    public InterventionDto cloturerIntervention(@PathVariable int id,
                                                @RequestBody(required = false) ClotureInterventionRequest request) {
        return interventionService.cloturer(id, request);
    }
}
