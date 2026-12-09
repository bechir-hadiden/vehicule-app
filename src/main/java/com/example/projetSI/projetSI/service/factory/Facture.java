package com.example.projetSI.projetSI.service.factory;

public interface Facture {
    String getType();
    String generer(Long idContrat, double montant);
}
