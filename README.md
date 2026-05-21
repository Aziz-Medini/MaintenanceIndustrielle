# Maintenance industrielle

Stack : **MySQL** + **Spring Boot** (backend) + **Android Java** (mobile).

## 1. Base MySQL

```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/donnees_exemple.sql
```

## 2. Backend Spring Boot

Configurer le mot de passe MySQL dans `backend/src/main/resources/application.properties` :

```properties
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

Lancer :

```bash
cd backend
mvn spring-boot:run
```

API disponible sur `http://localhost:8080/api/` :

| Méthode | URL | Description |
|---------|-----|-------------|
| GET | `/machines` | Liste machines |
| GET | `/pannes` | Pannes ouvertes |
| POST | `/pannes` | Signaler une panne |
| GET | `/interventions/planning` | Planning |
| GET | `/interventions/{id}/techniciens` | Techniciens assignés |
| POST | `/interventions/{id}/cloturer` | Clôturer intervention (+ historique) |
| GET | `/historique?codeMachine=` | Historique (filtre optionnel) |

## 3. Application Android

- Ouvrir le dossier `android/` dans Android Studio (ou `./gradlew.bat assembleDebug` si JDK installé).
- Émulateur : l’API pointe vers `http://10.0.2.2:8080/api/` (localhost du PC).
- Appareil physique : remplacer l’IP dans `ApiClient.java` par l’IP du PC.

Écrans :

| Activité | Fonction |
|----------|----------|
| `MainActivity` | Menu |
| `MachineListActivity` | Liste machines |
| `PannesOuvertesActivity` | Pannes ouvertes / en cours |
| `SignalementPanneActivity` | Signalement pannes |
| `PlanningActivity` | Planning → clic → techniciens |
| `HistoriqueActivity` | Historique + filtre code machine |
| `TechniciensAssignesActivity` | Techniciens + clôture intervention |

## 4. Structure projet

```
MaintenanceIndustrielle/
├── database/          SQL
├── backend/           Spring Boot
└── android/           App Android
```
