package com.example.projetSI.projetSI.service.isp;

import com.example.projetSI.projetSI.domain.Vehicule;

/**
 * ISP : Contrat dedie aux modifications et suppression de vehicules.
 */
public interface IVehiculeOperationsService {
    Vehicule ajouter(Vehicule vehicule);
    Vehicule modifier(Long id, Vehicule vehicule);
    void supprimer(Long id);
}
