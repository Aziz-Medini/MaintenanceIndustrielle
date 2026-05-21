package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.Technicien;
import org.springframework.data.jpa.repository.JpaRepository;

/** Repository simple pour valider l'id technicien lors de la clôture. */
public interface TechnicienRepository extends JpaRepository<Technicien, Integer> {
}
