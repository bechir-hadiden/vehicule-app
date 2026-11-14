package com.example.projetSI.projetSI.service.strategy;

/**
 * GoF Strategy & OCP :
 * Abstraction commune pour toutes les politiques tarifaires de location.
 */
public interface StrategieTarification {
    double calculer(double tarifJournalier, int jours);
}
