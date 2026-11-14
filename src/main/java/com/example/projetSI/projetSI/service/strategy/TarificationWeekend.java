package com.example.projetSI.projetSI.service.strategy;

import org.springframework.stereotype.Component;

/**
 * Tarif week-end : reduction de 10%
 */
@Component("weekend")
public class TarificationWeekend implements StrategieTarification {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return (tarifJournalier * jours) * 0.90;
    }
}
