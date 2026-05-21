package com.maintenance.industrielle.controller;

import com.maintenance.industrielle.dto.MachineDto;
import com.maintenance.industrielle.service.MachineService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Couche Controller : expose les endpoints REST (JSON).
 * GET /api/machines → liste des machines (requête SQL n°1).
 */
@RestController
@RequestMapping("/api/machines")
public class MachineController {

    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    /** Délègue la logique au service ; ne contient pas de règles métier. */
    @GetMapping
    public List<MachineDto> getMachines() {
        return machineService.findAll();
    }
}
