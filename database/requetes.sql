USE maintenance_industrielle;

-- 1) Liste des machines
SELECT id, code_machine, nom, type_machine, emplacement, statut
FROM machines
ORDER BY nom;

-- 2) Signalement d'une panne
INSERT INTO pannes (machine_id, titre, description, gravite, signale_par)
VALUES (?, ?, ?, ?, ?);

UPDATE machines SET statut = 'en_panne' WHERE id = ?;

-- 3) Pannes ouvertes avec machine
SELECT p.id, m.code_machine, m.nom AS machine, p.titre, p.gravite, p.statut, p.date_signalement
FROM pannes p
JOIN machines m ON m.id = p.machine_id
WHERE p.statut IN ('ouverte', 'en_cours')
ORDER BY p.date_signalement DESC;

-- 4) Planning des interventions (à venir)
SELECT
  i.id,
  m.code_machine,
  m.nom AS machine,
  i.titre,
  i.type_intervention,
  i.date_planifiee,
  i.statut,
  i.priorite
FROM interventions i
JOIN machines m ON m.id = i.machine_id
WHERE i.statut IN ('planifiee', 'en_cours')
  AND i.date_planifiee >= CURDATE()
ORDER BY i.date_planifiee;

-- 5) Techniciens assignés à une intervention
SELECT
  t.id,
  t.matricule,
  CONCAT(t.prenom, ' ', t.nom) AS nom_complet,
  it.role_assignation
FROM intervention_techniciens it
JOIN techniciens t ON t.id = it.technicien_id
WHERE it.intervention_id = ?;

-- 6) Historique maintenance d'une machine
SELECT * FROM v_historique_maintenance
WHERE code_machine = ?
ORDER BY date_action DESC;

-- 7) Clôturer une intervention + historique
START TRANSACTION;

UPDATE interventions
SET statut = 'terminee', date_fin = NOW()
WHERE id = ?;

UPDATE pannes
SET statut = 'resolue', date_resolution = NOW()
WHERE id = (SELECT panne_id FROM interventions WHERE id = ?);

UPDATE machines SET statut = 'operationnelle'
WHERE id = (SELECT machine_id FROM interventions WHERE id = ?);

INSERT INTO historique_maintenance (intervention_id, machine_id, technicien_id, action, commentaire)
VALUES (?, ?, ?, 'Intervention terminée', ?);

COMMIT;
