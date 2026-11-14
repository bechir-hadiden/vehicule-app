package com.example.projetSI.projetSI.service.strategy;

import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Service de calcul tarifaire utilisant le patron Strategy et le principe OCP.
 * Grace a l'injection de Map<String, StrategieTarification>, aucune modification
 * de cette classe n'est requise lorsqu'une nouvelle politique de prix est ajoutee.
 */
@Service
public class TarificationService {

    private final Map<String, StrategieTarification> strategies;

    public TarificationService(Map<String, StrategieTarification> strategies) {
        this.strategies = strategies;
    }

    public double calculer(String typeTarif, double tarifJournalier, int jours) {
        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }
        if (tarifJournalier <= 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être positif");
        }

        String cle = (typeTarif == null || typeTarif.trim().isEmpty()) ? "standard" : typeTarif.trim();
        StrategieTarification strategie = trouverStrategie(cle);

        if (strategie == null) {
            throw new IllegalArgumentException("Type de tarif inconnu : '" + typeTarif + "'. Politiques disponibles : " + getTypesDisponibles());
        }

        return Math.round(strategie.calculer(tarifJournalier, jours) * 100.0) / 100.0;
    }

    private StrategieTarification trouverStrategie(String typeTarif) {
        String cleanType = typeTarif.toLowerCase(Locale.ROOT);
        if (strategies.containsKey(cleanType)) {
            return strategies.get(cleanType);
        }
        for (Map.Entry<String, StrategieTarification> entry : strategies.entrySet()) {
            String k = entry.getKey().toLowerCase(Locale.ROOT);
            if (k.equalsIgnoreCase(cleanType) || k.equalsIgnoreCase("tarification" + cleanType) || cleanType.equalsIgnoreCase(k.replace("tarification", ""))) {
                return entry.getValue();
            }
        }
        return null;
    }

    public Set<String> getTypesDisponibles() {
        return strategies.keySet();
    }
}
