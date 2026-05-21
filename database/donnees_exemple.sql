USE maintenance_industrielle;

INSERT INTO techniciens (matricule, nom, prenom, email, specialite) VALUES
('TEC001', 'Martin', 'Paul', 'p.martin@entreprise.fr', 'Mécanique'),
('TEC002', 'Dupont', 'Sophie', 's.dupont@entreprise.fr', 'Électricité');

INSERT INTO machines (code_machine, nom, type_machine, emplacement, statut) VALUES
('MCH-001', 'Presse hydraulique A', 'Presse', 'Atelier 1', 'operationnelle'),
('MCH-002', 'Convoyeur ligne B', 'Convoyeur', 'Atelier 2', 'operationnelle');

INSERT INTO pannes (machine_id, titre, description, gravite, signale_par) VALUES
(1, 'Fuite hydraulique', 'Fuite visible au vérin principal', 'critique', 'Opérateur Ligne 1');

INSERT INTO interventions (machine_id, panne_id, type_intervention, titre, date_planifiee, priorite) VALUES
(1, 1, 'corrective', 'Réparation vérin presse A', DATE_ADD(NOW(), INTERVAL 1 DAY), 'haute');

INSERT INTO intervention_techniciens (intervention_id, technicien_id, role_assignation) VALUES
(1, 1, 'responsable'),
(1, 2, 'assistant');

INSERT INTO historique_maintenance (intervention_id, machine_id, technicien_id, action, commentaire) VALUES
(1, 1, 1, 'Diagnostic initial', 'Fuite localisée au vérin principal');
