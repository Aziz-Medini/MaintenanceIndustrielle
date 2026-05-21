package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.InterventionTechnicien;
import com.maintenance.industrielle.entity.InterventionTechnicienId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

/** Accès à la table d'association intervention_techniciens (clé composée). */
public interface InterventionTechnicienRepository extends JpaRepository<InterventionTechnicien, InterventionTechnicienId> {

    @Query("SELECT it FROM InterventionTechnicien it JOIN FETCH it.technicien t WHERE it.id.interventionId = :interventionId")
    List<InterventionTechnicien> findByInterventionId(int interventionId);
}
