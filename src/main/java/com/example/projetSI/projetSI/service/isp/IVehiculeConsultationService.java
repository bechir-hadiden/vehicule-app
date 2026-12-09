package com.example.projetSI.projetSI.service.isp;

import com.example.projetSI.projetSI.domain.Vehicule;
import java.util.List;

public interface IVehiculeConsultationService {
    Vehicule consulter(Long id);
    List<Vehicule> consulterTous();
}
