package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.service.factory.Facture;
import com.example.projetSI.projetSI.service.factory.FactureFactory;
import com.example.projetSI.projetSI.service.factory.TypeFacture;
import com.example.projetSI.projetSI.service.strategy.TarificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@Tag(name = "Atelier GoF & SOLID : Tarification & Factory", description = "Endpoints de demonstration et de test des patrons Strategy, Factory et des principes SOLID")
@RestController
@AllArgsConstructor
@RequestMapping("/atelier")
@CrossOrigin(origins = "*")
public class TarificationRestController {

    private final TarificationService tarificationService;
    private final FactureFactory factureFactory;

    @Operation(summary = "Calculer le prix d'une location (Patron Strategy)", description = "Calcule le montant selon la strategie choisie : standard, weekend (-10%), longueDuree (-20%), entreprise (-15%)")
    @GetMapping("/tarification/calculer")
    public Map<String, Object> calculerTarif(
            @RequestParam(defaultValue = "standard") String typeTarif,
            @RequestParam double tarifJournalier,
            @RequestParam int jours) {
        double montant = tarificationService.calculer(typeTarif, tarifJournalier, jours);
        return Map.of(
                "typeTarif", typeTarif,
                "tarifJournalier", tarifJournalier,
                "jours", jours,
                "montantTotal", montant
        );
    }

    @Operation(summary = "Lister les strategies de tarification disponibles", description = "Retourne la liste des beans StrategieTarification injectes dynamiquement (OCP)")
    @GetMapping("/tarification/strategies")
    public Set<String> getStrategiesDisponibles() {
        return tarificationService.getTypesDisponibles();
    }

    @Operation(summary = "Generer un document facture (Patron Factory)", description = "Cree et genere une facture PDF ou EXCEL via la FactureFactory")
    @PostMapping("/facture/generer")
    public Map<String, String> genererFacture(
            @RequestParam TypeFacture type,
            @RequestParam Long idContrat,
            @RequestParam double montant) {
        Facture facture = factureFactory.creerFacture(type);
        String resultat = facture.generer(idContrat, montant);
        return Map.of(
                "typeFacture", facture.getType(),
                "resultat", resultat
        );
    }
}
