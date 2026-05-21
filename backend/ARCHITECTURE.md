# Architecture backend — guide présentation

## Couches (de haut en bas)

1. **controller/** — Endpoints REST `/api/...` (JSON)
2. **service/** — Règles métier, `@Transactional`
3. **repository/** — Accès MySQL via JPA
4. **entity/** — Mapping tables ↔ classes Java
5. **dto/** — Objets JSON pour l'application Android
6. **enums/** — Valeurs ENUM MySQL en Java

## Correspondance requetes.sql

| N° | Fichier service principal |
|----|---------------------------|
| 1 | MachineService |
| 2 | PanneService.signaler |
| 3 | PanneService.findOuvertes |
| 4 | InterventionService.getPlanning |
| 5 | InterventionService.getTechniciensAssignes |
| 6 | HistoriqueService |
| 7 | InterventionService.cloturer |

## Lancer

```bash
cd backend
mvn spring-boot:run
```

Test : http://localhost:8080/api/machines
