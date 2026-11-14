package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
}
