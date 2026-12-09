package com.example.projetSI.projetSI.service.factory;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FactureFactory {

    private final Map<String, Facture> factures;

    public FactureFactory(Map<String, Facture> factures) {
        this.factures = factures;
    }

    public Facture creerFacture(TypeFacture type) {
        if (type == null) {
            throw new IllegalArgumentException("Le type de facture est obligatoire (PDF ou EXCEL)");
        }
        return switch (type) {
            case PDF -> factures.get("facturePdf");
            case EXCEL -> factures.get("factureExcel");
        };
    }
}
