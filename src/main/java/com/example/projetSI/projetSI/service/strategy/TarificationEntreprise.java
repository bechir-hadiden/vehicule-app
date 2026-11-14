package com.example.projetSI.projetSI.service.strategy;

import org.springframework.stereotype.Component;

/**
 * Tarif entreprise : reduction de 15%
 * Ajoute conformement au principe OCP (Ouvert a l'extension, ferme a la modification)
 */
@Component("entreprise")
public class TarificationEntreprise implements StrategieTarification {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return (tarifJournalier * jours) * 0.85;
    }
}
