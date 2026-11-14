package com.example.projetSI.projetSI.service.factory;

/**
 * GoF Factory Method : Produit abstrait Facture
 */
public interface Facture {
    String getType();
    String generer(Long idContrat, double montant);
}
