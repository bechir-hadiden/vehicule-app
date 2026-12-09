# AutoLoc API — Gestion de Location de Véhicules

API REST développée avec **Spring Boot** dans le cadre du module **Architecture des Systèmes d'Information (ASI — ESPRIT)**.  
Elle permet la gestion complète d'une agence de location de véhicules (**AutoLoc**) : parc automobile, agences, clients, employés, équipements, réservations, contrats, paiements et maintenances.

---

## 🛠️ Stack Technique

- **Langage :** Java 17
- **Framework :** Spring Boot (4.1.1) — Spring Web MVC, Spring Data JPA, Jakarta Bean Validation
- **Base de données :** PostgreSQL (production/dev) & H2 (tests automatisés)
- **Documentation API :** SpringDoc OpenAPI / Swagger UI (`2.7.0`)
- **Outils :** Maven, Lombok

---

## 📂 Architecture du Projet

```text
src/main/java/com/example/projetSI/projetSI/
├── config/                  # Configuration OpenAPI / Swagger (SpringDocConfig)
├── domain/                  # 9 Entités JPA, énumérations et associations (@OneToOne, @OneToMany, @ManyToMany)
├── repository/              # 9 Repositories Spring Data JPA (CRUD, méthodes dérivées, requêtes JPQL)
├── service/                 # Couche métier (Interfaces + Implémentations + Affectation/Désaffectation)
│   ├── factory/             # Patron GoF Factory (FactureFactory : PDF / EXCEL)
│   ├── isp/                 # Principe SOLID ISP (Interfaces ségrégées)
│   ├── log/                 # Principe SOLID SRP & DIP (JournalisationService)
│   ├── strategy/            # Patron GoF Strategy & OCP (TarificationStandard, Weekend, LongueDuree, Entreprise)
│   └── validator/           # Principe SOLID SRP (VehiculeValidator)
└── web/
    ├── controller/          # Contrôleurs REST (CRUD, Recherches, JPQL, Affectation/Désaffectation, Atelier GoF)
    │   └── dto/             # Contrôleurs REST basés sur les DTOs avec validation @Valid (/api/dto/...)
    └── dto/                 # 9 classes DTO + AutoLocMapper (Entity <-> DTO)
```

---

## ✨ Fonctionnalités Implémentées

1. **Modèle de Données & Associations JPA (`domain`) :**
   - **9 Entités :** `Vehicule`, `Agence`, `Client`, `Employe`, `Equipement`, `Reservation`, `Contrat`, `Paiement`, `Maintenance`.
   - **Associations :** `@OneToOne` (`Contrat` ↔ `Reservation`), `@OneToMany` / `@ManyToOne` (`Agence` ↔ `Vehicule`/`Employe`, `Client` ↔ `Reservation`, `Vehicule` ↔ `Reservation`/`Maintenance`, `Contrat` ↔ `Paiement`), `@ManyToMany` (`Vehicule` ↔ `Equipement` via `vehicule_equipement`).

2. **Couche Accès aux Données (`repository`) :**
   - Opérations CRUD via `JpaRepository`.
   - **18 scénarios de méthodes dérivées Spring Data JPA** (`Containing`, `StartingWith`, `EndingWith`, `GreaterThan`, `LessThan`, `Between`, `OrderBy`, etc.).
   - **Requêtes JPQL (`@Query`)** pour les filtrages et agrégations (`getVehiculesByAgence`, `countVehiculesByAgence`, `getReservationsByClient`, `countReservationsByClient`).

3. **Couche Métier, SOLID & Patrons GoF (`service`) :**
   - **CRUD complets** + **Affectation / Désaffectation** pour toutes les associations.
   - **SRP & DIP :** Séparation de la validation (`VehiculeValidator`) et de la journalisation (`JournalisationService`).
   - **Strategy & OCP :** Calcul des tarifs de location (`standard`, `weekend` -10%, `longueDuree` -20%, `entreprise` -15%).
   - **Factory :** Génération de factures (`PDF` / `EXCEL`) via `FactureFactory`.

4. **API REST, DTOs & Swagger (`web`) :**
   - Contrôleurs REST annotés `@Tag` et `@Operation` pour Swagger UI.
   - Couche **DTO** (`/api/dto/...`) avec mapping centralisé (`AutoLocMapper`) et validation Bean Validation (`@Valid`).

---

## ⚙️ Installation & Démarrage

### 1. Prérequis
- **JDK 17+**
- **PostgreSQL** (base de données `autoloc_db` sur le port `5432`)
- **Maven** (ou wrapper `mvnw` inclus)

### 2. Configuration (`src/main/resources/application.properties`)
```properties
spring.application.name=autoloc-api
server.port=8081

spring.datasource.url=jdbc:postgresql://localhost:5432/autoloc_db
spring.datasource.username=postgres
spring.datasource.password=votre_mot_de_passe
```

### 3. Lancer l'application
```bash
./mvnw spring-boot:run
```
*(Sur Windows PowerShell : `.\mvnw.cmd spring-boot:run`)*

### 4. Exécuter les tests
```bash
./mvnw test
```
*(Les tests utilisent une base H2 en mémoire configurée dans `src/test/resources/application.properties`.)*

---

## 🌐 Documentation Interactive (Swagger UI)

Une fois l'application démarrée sur le port **8081**, ouvrez :

- **Swagger UI :** http://localhost:8081/swagger-ui/index.html
- **OpenAPI JSON :** http://localhost:8081/v3/api-docs
