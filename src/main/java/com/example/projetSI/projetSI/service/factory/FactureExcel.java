package com.example.projetSI.projetSI.service.factory;

import org.springframework.stereotype.Component;

@Component("factureExcel")
public class FactureExcel implements Facture {

    @Override
    public String getType() {
        return "EXCEL";
    }

    @Override
    public String generer(Long idContrat, double montant) {
        return "Fichier Excel de facturation généré avec succès pour le contrat #" + idContrat + " - Montant: " + montant + " DT";
    }
}
