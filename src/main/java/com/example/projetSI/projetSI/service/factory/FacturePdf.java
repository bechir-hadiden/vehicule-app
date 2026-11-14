package com.example.projetSI.projetSI.service.factory;

import org.springframework.stereotype.Component;

@Component("facturePdf")
public class FacturePdf implements Facture {

    @Override
    public String getType() {
        return "PDF";
    }

    @Override
    public String generer(Long idContrat, double montant) {
        return "Facture PDF générée avec succès pour le contrat #" + idContrat + " - Montant total: " + montant + " DT";
    }
}
