package com.maintenance.industrielle.repository;

import com.maintenance.industrielle.entity.Machine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/** Repository JPA : CRUD sur la table machines + recherche par code. */
public interface MachineRepository extends JpaRepository<Machine, Integer> {
    Optional<Machine> findByCodeMachine(String codeMachine);
}
