package com.maintenance.industrielle.service;

import com.maintenance.industrielle.dto.MachineDto;
import com.maintenance.industrielle.repository.MachineRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/** Couche Service : logique métier et conversion Entity → DTO. */
@Service
public class MachineService {

    private final MachineRepository machineRepository;

    public MachineService(MachineRepository machineRepository) {
        this.machineRepository = machineRepository;
    }

    /** Récupère toutes les machines et les transforme en JSON via MachineDto. */
    public List<MachineDto> findAll() {
        return machineRepository.findAll().stream()
                .map(MachineDto::from) // méthode statique de mapping
                .toList();
    }
}
