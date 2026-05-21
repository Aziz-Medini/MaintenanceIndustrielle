package com.maintenance.industrielle.controller;

import com.maintenance.industrielle.dto.PanneDto;
import com.maintenance.industrielle.dto.PanneRequest;
import com.maintenance.industrielle.service.PanneService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * API des pannes : consultation et signalement.
 * GET = requête SQL n°3 | POST = requête SQL n°2.
 */
@RestController
@RequestMapping("/api/pannes")
public class PanneController {

    private final PanneService panneService;

    public PanneController(PanneService panneService) {
        this.panneService = panneService;
    }

    @GetMapping
    public List<PanneDto> getPannesOuvertes() {
        return panneService.findOuvertes();
    }

    /** Corps JSON converti automatiquement en PanneRequest par Jackson. */
    @PostMapping
    public PanneDto signalerPanne(@RequestBody PanneRequest request) {
        return panneService.signaler(request);
    }
}
