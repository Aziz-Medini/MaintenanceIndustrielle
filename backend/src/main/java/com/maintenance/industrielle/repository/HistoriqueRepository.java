package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.HistoriqueMaintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface HistoriqueRepository extends JpaRepository<HistoriqueMaintenance, Integer> {

    /** Joint machine, intervention et technicien ; filtre optionnel par code machine. */
    @Query("""
        SELECT h FROM HistoriqueMaintenance h
        JOIN FETCH h.machine m
        JOIN FETCH h.intervention i
        LEFT JOIN FETCH h.technicien t
        WHERE (:codeMachine IS NULL OR m.codeMachine = :codeMachine)
        ORDER BY h.dateAction DESC
        """)
    List<HistoriqueMaintenance> findHistorique(String codeMachine);
}
