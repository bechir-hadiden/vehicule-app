package com.example.projetSI.projetSI.service.strategy;

import org.springframework.stereotype.Component;

/**
 * Tarif standard : tarif journalier * nombre de jours
 */
@Component("standard")
public class TarificationStandard implements StrategieTarification {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return tarifJournalier * jours;
    }
}
