package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Vehicule;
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
}
