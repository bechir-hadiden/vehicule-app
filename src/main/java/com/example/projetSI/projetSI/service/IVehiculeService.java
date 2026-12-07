package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.CategorieVehicule;
import com.example.projetSI.projetSI.domain.StatutVehicule;
import com.example.projetSI.projetSI.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAllVehicules();
    Vehicule retrieveVehicule(Long vehiculeId);
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule modifyVehicule(Vehicule vehicule);
    void removeVehicule(Long vehiculeId);

    // Methode refactorisee appliquant SRP et DIP
    Vehicule ajouter(Vehicule vehicule);

    // Methode utilisant le patron GoF Strategy et OCP
    double calculerTarif(Vehicule vehicule, int nombreJours);
    double calculerTarif(Long vehiculeId, int nombreJours, String typeTarif);

    // TP 1 - Recherches simples, partielles, numériques, combinées et tri
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findVehiculesDisponibles();
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByModeleStartingWith(String modele);
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
    List<Vehicule> findByMarqueAndStatutDisponible(String marque);
    List<Vehicule> findVehiculesSuvOuBerline();
    List<Vehicule> findByMarqueAndTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> findVehiculesDisponiblesOrderByTarifAsc();
    List<Vehicule> findAllOrderByTarifDesc();

    // TP 2 - Requêtes JPQL
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();

    // Affectation et Désaffectation
    Vehicule affecterVehiculeAAgence(Long idVehicule, Long idAgence);
    Vehicule desaffecterVehiculeDeAgence(Long idVehicule);
    Vehicule affecterEquipementAVehicule(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipementDeVehicule(Long idVehicule, Long idEquipement);
}
