package com.maintenance.industrielle.model;

public class ClotureInterventionRequest {

    private Integer technicienId;
    private String commentaire;

    public ClotureInterventionRequest(Integer technicienId, String commentaire) {
        this.technicienId = technicienId;
        this.commentaire = commentaire;
    }

    public Integer getTechnicienId() { return technicienId; }
    public String getCommentaire() { return commentaire; }
}
