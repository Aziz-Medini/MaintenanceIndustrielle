package com.maintenance.industrielle.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
/** Clé primaire composée (intervention_id + technicien_id) pour la table d'association. */
public class InterventionTechnicienId implements Serializable {

    @Column(name = "intervention_id")
    private Integer interventionId;

    @Column(name = "technicien_id")
    private Integer technicienId;

    public InterventionTechnicienId() {}

    public InterventionTechnicienId(Integer interventionId, Integer technicienId) {
        this.interventionId = interventionId;
        this.technicienId = technicienId;
    }

    public Integer getInterventionId() { return interventionId; }
    public void setInterventionId(Integer interventionId) { this.interventionId = interventionId; }
    public Integer getTechnicienId() { return technicienId; }
    public void setTechnicienId(Integer technicienId) { this.technicienId = technicienId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof InterventionTechnicienId that)) return false;
        return Objects.equals(interventionId, that.interventionId)
                && Objects.equals(technicienId, that.technicienId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(interventionId, technicienId);
    }
}
