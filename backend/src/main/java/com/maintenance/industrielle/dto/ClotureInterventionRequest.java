package com.maintenance.industrielle.dto;

/** DTO d'entrée pour POST /api/interventions/{id}/cloturer (technicien et commentaire optionnels). */
public class ClotureInterventionRequest {

    private Integer technicienId;
    private String commentaire;

    public Integer getTechnicienId() { return technicienId; }
    public void setTechnicienId(Integer technicienId) { this.technicienId = technicienId; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
