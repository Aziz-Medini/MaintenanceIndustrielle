package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.Intervention;
import com.maintenance.industrielle.enums.StatutIntervention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface InterventionRepository extends JpaRepository<Intervention, Integer> {

    /** Planning : interventions futures ou du jour, statut planifiee/en_cours. */
    @Query("SELECT i FROM Intervention i JOIN FETCH i.machine m WHERE i.statut IN :statuts AND i.datePlanifiee >= :depuis ORDER BY i.datePlanifiee")
    List<Intervention> findPlanning(List<StatutIntervention> statuts, LocalDateTime depuis);
}
