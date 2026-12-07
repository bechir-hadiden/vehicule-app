package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion Véhicules", description = "Gestion des operations CRUD et calculs tarifaires pour les Vehicules")
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@CrossOrigin(origins = "*")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Recuperer tous les vehicules", description = "Permet de recuperer la liste complete de toutes les entites Vehicule en base de donnees")
    @GetMapping({"/retrieve-all-vehicules", ""})
    public List<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicules();
    }

    @Operation(summary = "Recuperer un(e) vehicule par son identifiant", description = "Permet de recuperer un(e) Vehicule grace a son ID unique")
    @GetMapping({"/retrieve-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.retrieveVehicule(vehiculeId);
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) vehicule (SRP refactorise)", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Vehicule avec validation SRP et journalisation")
    @PostMapping({"/add-vehicule", "/ajouter", ""})
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouter(vehicule);
    }

    @Operation(summary = "Modifier un(e) vehicule", description = "Permet de mettre a jour les informations d'un(e) Vehicule existant(e)")
    @PutMapping({"/modify-vehicule", ""})
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifyVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un(e) vehicule par son identifiant", description = "Permet de supprimer un(e) Vehicule de la base a partir de son ID")
    @DeleteMapping({"/remove-vehicule/{vehicule-id}", "/{vehicule-id}"})
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    @Operation(summary = "Calculer le tarif d'une location (GoF Strategy)", description = "Calcule le prix selon la politique tarifaire demandee (standard, weekend, longueDuree, entreprise)")
    @GetMapping("/{vehicule-id}/calculer-tarif")
    public double calculerTarifVehicule(
            @PathVariable("vehicule-id") Long vehiculeId,
            @RequestParam int jours,
            @RequestParam(defaultValue = "standard") String typeTarif) {
        return vehiculeService.calculerTarif(vehiculeId, jours, typeTarif);
    }

    // --- TP 1 : Recherches dérivées Spring Data JPA ---

    @Operation(summary = "Scénario 1 : Rechercher par marque précise", description = "Rechercher tous les véhicules ayant une marque précise")
    @GetMapping("/search/marque/{marque}")
    public List<Vehicule> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "Scénario 2 : Rechercher par catégorie", description = "Rechercher tous les véhicules d'une catégorie donnée")
    @GetMapping("/search/categorie/{categorie}")
    public List<Vehicule> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @Operation(summary = "Scénario 3 : Rechercher les véhicules disponibles", description = "Rechercher les véhicules ayant un statut DISPONIBLE")
    @GetMapping("/search/disponibles")
    public List<Vehicule> findVehiculesDisponibles() {
        return vehiculeService.findVehiculesDisponibles();
    }

    @Operation(summary = "Scénario 5 : Marque contenant une chaîne", description = "Rechercher les véhicules dont la marque contient une chaîne saisie")
    @GetMapping("/search/marque-containing")
    public List<Vehicule> findByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @Operation(summary = "Scénario 6 : Modèle commençant par une chaîne", description = "Rechercher les véhicules dont le modèle commence par une chaîne saisie")
    @GetMapping("/search/modele-starting-with")
    public List<Vehicule> findByModeleStartingWith(@RequestParam String prefixe) {
        return vehiculeService.findByModeleStartingWith(prefixe);
    }

    @Operation(summary = "Scénario 8 : Tarif supérieur à un seuil (100 DT par défaut)", description = "Rechercher les véhicules dont le tarif est supérieur au montant indiqué")
    @GetMapping("/search/tarif-superieur")
    public List<Vehicule> findByTarifGreaterThan(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierGreaterThan(tarif);
    }

    @Operation(summary = "Scénario 9 : Tarif inférieur à un seuil (50 DT par défaut)", description = "Rechercher les véhicules dont le tarif est inférieur au montant indiqué")
    @GetMapping("/search/tarif-inferieur")
    public List<Vehicule> findByTarifLessThan(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierLessThan(tarif);
    }

    @Operation(summary = "Scénario 10 : Tarif supérieur ou égal à un seuil (80 DT par défaut)", description = "Rechercher les véhicules dont le tarif est supérieur ou égal au montant indiqué")
    @GetMapping("/search/tarif-superieur-egal")
    public List<Vehicule> findByTarifGreaterThanEqual(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Operation(summary = "Scénario 11 : Marque donnée ET statut DISPONIBLE", description = "Rechercher les véhicules d'une marque donnée et disponibles")
    @GetMapping("/search/marque-disponible")
    public List<Vehicule> findByMarqueAndDisponible(@RequestParam String marque) {
        return vehiculeService.findByMarqueAndStatutDisponible(marque);
    }

    @Operation(summary = "Scénario 12 : Catégorie SUV OU BERLINE", description = "Rechercher les véhicules appartenant à la catégorie SUV ou BERLINE")
    @GetMapping("/search/suv-ou-berline")
    public List<Vehicule> findSuvOuBerline() {
        return vehiculeService.findVehiculesSuvOuBerline();
    }

    @Operation(summary = "Scénario 13 : Marque donnée ET tarif inférieur à un seuil (100 DT par défaut)", description = "Rechercher les véhicules d'une marque donnée dont le tarif est inférieur au seuil")
    @GetMapping("/search/marque-tarif-inferieur")
    public List<Vehicule> findByMarqueAndTarifInferieur(
            @RequestParam String marque,
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.findByMarqueAndTarifInferieur(marque, tarif);
    }

    @Operation(summary = "Scénario 17 : Véhicules disponibles triés par tarif croissant", description = "Afficher les véhicules disponibles classés par tarif croissant")
    @GetMapping("/search/disponibles-tri-croissant")
    public List<Vehicule> findDisponiblesOrderByTarifAsc() {
        return vehiculeService.findVehiculesDisponiblesOrderByTarifAsc();
    }

    @Operation(summary = "Scénario 18 : Tous les véhicules triés par tarif décroissant", description = "Afficher les véhicules classés par tarif décroissant")
    @GetMapping("/search/tri-decroissant")
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeService.findAllOrderByTarifDesc();
    }

    // --- TP 2 : Requêtes JPQL ---

    @Operation(summary = "TP2 : Véhicules d'une agence", description = "Afficher les véhicules appartenant à une agence donnée (JPQL)")
    @GetMapping("/by-agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(summary = "TP2 : Compter les véhicules par agence", description = "Compter le nombre de véhicules de chaque agence (JPQL)")
    @GetMapping("/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    // --- Affectation & Désaffectation ---

    @Operation(summary = "Affecter un véhicule à une agence", description = "Associe un véhicule existant à une agence existante")
    @PutMapping("/affecter-agence/{idVehicule}/{idAgence}")
    public Vehicule affecterVehiculeAAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehiculeAAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence", description = "Supprime le lien entre un véhicule et son agence")
    @PutMapping("/desaffecter-agence/{idVehicule}")
    public Vehicule desaffecterVehiculeDeAgence(@PathVariable Long idVehicule) {
        return vehiculeService.desaffecterVehiculeDeAgence(idVehicule);
    }

    @Operation(summary = "Affecter un équipement à un véhicule (ManyToMany)", description = "Ajoute un équipement à la liste des équipements du véhicule")
    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipementAVehicule(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipementAVehicule(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule (ManyToMany)", description = "Retire un équipement de la liste des équipements du véhicule")
    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipementDeVehicule(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipementDeVehicule(idVehicule, idEquipement);
    }
}
