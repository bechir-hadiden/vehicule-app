package com.example.projetSI.projetSI.service.isp;

import com.example.projetSI.projetSI.domain.Vehicule;
import java.util.List;

/**
 * ISP (Interface Segregation Principle) :
 * Contrat dedie uniquement a la consultation des vehicules.
 */
public interface IVehiculeConsultationService {
    Vehicule consulter(Long id);
    List<Vehicule> consulterTous();
}
