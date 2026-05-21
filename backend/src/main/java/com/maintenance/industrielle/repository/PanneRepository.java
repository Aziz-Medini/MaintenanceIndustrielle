package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.Panne;
import com.maintenance.industrielle.enums.StatutPanne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PanneRepository extends JpaRepository<Panne, Integer> {

    /** JPQL : charge les pannes avec leur machine (évite requêtes N+1). */
    @Query("SELECT p FROM Panne p JOIN FETCH p.machine m WHERE p.statut IN :statuts ORDER BY p.dateSignalement DESC")
    List<Panne> findByStatutInOrderByDateSignalementDesc(List<StatutPanne> statuts);
}
