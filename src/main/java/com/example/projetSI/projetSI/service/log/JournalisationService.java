package com.example.projetSI.projetSI.service.log;

/**
 * SRP & DIP :
 * Contrat d'abstraction pour la journalisation des operations metier.
 */
public interface JournalisationService {
    void journaliser(String message);
    void journaliserErreur(String message, Throwable throwable);
}
