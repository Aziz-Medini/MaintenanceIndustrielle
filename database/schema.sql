-- Application de gestion de maintenance industrielle
-- MySQL 8+

CREATE DATABASE IF NOT EXISTS maintenance_industrielle
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE maintenance_industrielle;

-- Techniciens
CREATE TABLE techniciens (
  id            INT AUTO_INCREMENT PRIMARY KEY,
  matricule     VARCHAR(20)  NOT NULL UNIQUE,
  nom           VARCHAR(80)  NOT NULL,
  prenom        VARCHAR(80)  NOT NULL,
  email         VARCHAR(120) UNIQUE,
  telephone     VARCHAR(20),
  specialite    VARCHAR(100),
  actif         TINYINT(1)   NOT NULL DEFAULT 1,
  created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Machines
CREATE TABLE machines (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  code_machine    VARCHAR(30)  NOT NULL UNIQUE,
  nom             VARCHAR(120) NOT NULL,
  type_machine    VARCHAR(80),
  emplacement       VARCHAR(120),
  date_mise_service DATE,
  statut          ENUM('operationnelle','en_panne','maintenance','hors_service')
                  NOT NULL DEFAULT 'operationnelle',
  created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Pannes (signalement)
CREATE TABLE pannes (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  machine_id      INT NOT NULL,
  titre           VARCHAR(150) NOT NULL,
  description     TEXT,
  gravite         ENUM('faible','moyenne','critique') NOT NULL DEFAULT 'moyenne',
  statut          ENUM('ouverte','en_cours','resolue','annulee') NOT NULL DEFAULT 'ouverte',
  date_signalement DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  date_resolution  DATETIME NULL,
  signale_par     VARCHAR(80),
  CONSTRAINT fk_panne_machine
    FOREIGN KEY (machine_id) REFERENCES machines(id)
    ON DELETE RESTRICT ON UPDATE CASCADE,
  INDEX idx_panne_machine (machine_id),
  INDEX idx_panne_statut (statut)
);

-- Interventions planifiées
CREATE TABLE interventions (
  id                INT AUTO_INCREMENT PRIMARY KEY,
  machine_id        INT NOT NULL,
  panne_id          INT NULL,
  type_intervention ENUM('preventive','corrective','inspection') NOT NULL,
  titre             VARCHAR(150) NOT NULL,
  description       TEXT,
  date_planifiee    DATETIME NOT NULL,
  date_debut        DATETIME NULL,
  date_fin          DATETIME NULL,
  statut            ENUM('planifiee','en_cours','terminee','annulee') NOT NULL DEFAULT 'planifiee',
  priorite          ENUM('basse','normale','haute') NOT NULL DEFAULT 'normale',
  CONSTRAINT fk_intervention_machine
    FOREIGN KEY (machine_id) REFERENCES machines(id)
    ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT fk_intervention_panne
    FOREIGN KEY (panne_id) REFERENCES pannes(id)
    ON DELETE SET NULL ON UPDATE CASCADE,
  INDEX idx_intervention_date (date_planifiee),
  INDEX idx_intervention_statut (statut)
);

-- Affectation techniciens <-> interventions
CREATE TABLE intervention_techniciens (
  intervention_id INT NOT NULL,
  technicien_id   INT NOT NULL,
  role_assignation ENUM('responsable','assistant') NOT NULL DEFAULT 'assistant',
  date_affectation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (intervention_id, technicien_id),
  CONSTRAINT fk_it_intervention
    FOREIGN KEY (intervention_id) REFERENCES interventions(id)
    ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT fk_it_technicien
    FOREIGN KEY (technicien_id) REFERENCES techniciens(id)
    ON DELETE RESTRICT ON UPDATE CASCADE
);

-- Historique maintenance (journal des actions terminées)
CREATE TABLE historique_maintenance (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  intervention_id INT NOT NULL,
  machine_id      INT NOT NULL,
  technicien_id   INT NULL,
  action          VARCHAR(200) NOT NULL,
  commentaire     TEXT,
  date_action     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_hist_intervention
    FOREIGN KEY (intervention_id) REFERENCES interventions(id)
    ON DELETE CASCADE,
  CONSTRAINT fk_hist_machine
    FOREIGN KEY (machine_id) REFERENCES machines(id)
    ON DELETE RESTRICT,
  CONSTRAINT fk_hist_technicien
    FOREIGN KEY (technicien_id) REFERENCES techniciens(id)
    ON DELETE SET NULL,
  INDEX idx_hist_machine_date (machine_id, date_action)
);

-- Vue pratique : historique enrichi
CREATE OR REPLACE VIEW v_historique_maintenance AS
SELECT
  h.id,
  h.date_action,
  m.code_machine,
  m.nom AS nom_machine,
  i.titre AS intervention_titre,
  i.type_intervention,
  CONCAT(t.prenom, ' ', t.nom) AS technicien,
  h.action,
  h.commentaire
FROM historique_maintenance h
JOIN machines m ON m.id = h.machine_id
JOIN interventions i ON i.id = h.intervention_id
LEFT JOIN techniciens t ON t.id = h.technicien_id
ORDER BY h.date_action DESC;
