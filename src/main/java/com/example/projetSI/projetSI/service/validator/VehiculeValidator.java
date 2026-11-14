package com.example.projetSI.projetSI.service.validator;

import com.example.projetSI.projetSI.domain.Vehicule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * SRP (Single Responsibility Principle) :
 * Cette classe a l'unique responsabilite de valider les regles metier liees a un Vehicule.
 */
@Component
public class VehiculeValidator {

    public void valider(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null");
        }
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le tarif doit être positif");
        }
        if (vehicule.getImmatriculation() == null || vehicule.getImmatriculation().trim().isEmpty()) {
            throw new IllegalArgumentException("L'immatriculation est obligatoire");
        }
        if (vehicule.getMarque() == null || vehicule.getMarque().trim().isEmpty()) {
            throw new IllegalArgumentException("La marque est obligatoire");
        }
        if (vehicule.getModele() == null || vehicule.getModele().trim().isEmpty()) {
            throw new IllegalArgumentException("Le modèle est obligatoire");
        }
    }
}
