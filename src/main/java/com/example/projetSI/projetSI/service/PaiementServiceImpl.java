package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Contrat;
import com.example.projetSI.projetSI.domain.Paiement;
import com.example.projetSI.projetSI.repository.ContratRepository;
import com.example.projetSI.projetSI.repository.PaiementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;

    @Override
    public List<Paiement> retrieveAllPaiements() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement retrievePaiement(Long paiementId) {
        return paiementRepository.findById(paiementId).orElse(null);
    }

    @Override
    public Paiement addPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement modifyPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void removePaiement(Long paiementId) {
        paiementRepository.deleteById(paiementId);
    }

    @Override
    @Transactional
    public Paiement affecterPaiementAContrat(Long idPaiement, Long idContrat) {
        Paiement paiement = paiementRepository.findById(idPaiement)
                .orElseThrow(() -> new IllegalArgumentException("Paiement introuvable : " + idPaiement));
        Contrat contrat = contratRepository.findById(idContrat)
                .orElseThrow(() -> new IllegalArgumentException("Contrat introuvable : " + idContrat));
        paiement.setContrat(contrat);
        return paiementRepository.save(paiement);
    }

    @Override
    @Transactional
    public Paiement desaffecterPaiementDeContrat(Long idPaiement) {
        Paiement paiement = paiementRepository.findById(idPaiement)
                .orElseThrow(() -> new IllegalArgumentException("Paiement introuvable : " + idPaiement));
        paiement.setContrat(null);
        return paiementRepository.save(paiement);
    }
}
