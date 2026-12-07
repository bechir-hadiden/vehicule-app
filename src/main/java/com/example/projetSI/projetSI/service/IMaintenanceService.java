package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    List<Maintenance> retrieveAllMaintenances();
    Maintenance retrieveMaintenance(Long maintenanceId);
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance modifyMaintenance(Maintenance maintenance);
    void removeMaintenance(Long maintenanceId);

    // TP 1 - Partie V
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);

    // Affectation et Désaffectation
    Maintenance affecterMaintenanceAVehicule(Long idMaintenance, Long idVehicule);
    Maintenance desaffecterMaintenanceDeVehicule(Long idMaintenance);
}
