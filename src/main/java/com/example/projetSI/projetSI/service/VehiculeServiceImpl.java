package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.StatutVehicule;
import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.repository.VehiculeRepository;
import com.example.projetSI.projetSI.service.log.JournalisationService;
import com.example.projetSI.projetSI.service.strategy.TarificationService;
import com.example.projetSI.projetSI.service.validator.VehiculeValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Application de SRP et DIP :
 * - VehiculeRepository (DIP) : abstraction injectee par Spring (pas de creation directe de persistance)
 * - VehiculeValidator (SRP) : validation des regles metier deleguee
 * - JournalisationService (SRP + DIP) : journalisation applicative deleguee
 * - TarificationService (Strategy + OCP) : calcul tarifaire extensible sans modifier cette classe
 */
@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisationService;
    private final TarificationService tarificationService;

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule retrieveVehicule(Long vehiculeId) {
        return vehiculeRepository.findById(vehiculeId).orElse(null);
    }

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return ajouter(vehicule);
    }

    @Override
    public Vehicule modifyVehicule(Vehicule vehicule) {
        vehiculeValidator.valider(vehicule);
        journalisationService.journaliser("Modification du véhicule ID: " + vehicule.getIdVehicule());
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void removeVehicule(Long vehiculeId) {
        journalisationService.journaliser("Suppression du véhicule ID: " + vehiculeId);
        vehiculeRepository.deleteById(vehiculeId);
    }

    @Override
    public Vehicule ajouter(Vehicule vehicule) {
        // 1. Delegation de la validation (SRP)
        vehiculeValidator.valider(vehicule);

        // 2. Delegation de la journalisation (SRP)
        journalisationService.journaliser("Ajout du véhicule : " + vehicule.getImmatriculation() + " (" + vehicule.getMarque() + " " + vehicule.getModele() + ")");

        // 3. Persistance deleguee au repository (DIP)
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public double calculerTarif(Vehicule vehicule, int nombreJours) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le véhicule ne peut pas être null");
        }
        double tarif = vehicule.getTarifJournalier() != null ? vehicule.getTarifJournalier().doubleValue() : 0.0;
        return tarificationService.calculer("standard", tarif, nombreJours);
    }

    @Override
    public double calculerTarif(Long vehiculeId, int nombreJours, String typeTarif) {
        Vehicule v = retrieveVehicule(vehiculeId);
        if (v == null) {
            throw new IllegalArgumentException("Véhicule introuvable avec l'ID: " + vehiculeId);
        }
        double tarif = v.getTarifJournalier() != null ? v.getTarifJournalier().doubleValue() : 0.0;
        return tarificationService.calculer(typeTarif, tarif, nombreJours);
    }

    // --- TP 1 : Méthodes dérivées Spring Data JPA ---

    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findByMarqueContaining(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    @Override
    public List<Vehicule> findByModeleStartingWith(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> findByMarqueAndStatutDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> findByMarqueAndTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    @Override
    public List<Vehicule> findVehiculesDisponiblesOrderByTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // --- TP 2 : Requêtes JPQL ---

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }
}
