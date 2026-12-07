package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Maintenance;
import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.repository.MaintenanceRepository;
import com.example.projetSI.projetSI.repository.VehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public List<Maintenance> retrieveAllMaintenances() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance retrieveMaintenance(Long maintenanceId) {
        return maintenanceRepository.findById(maintenanceId).orElse(null);
    }

    @Override
    public Maintenance addMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance modifyMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public void removeMaintenance(Long maintenanceId) {
        maintenanceRepository.deleteById(maintenanceId);
    }

    @Override
    public List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin) {
        return maintenanceRepository.findByDateFinBetween(dateDebut, dateFin);
    }

    @Override
    @Transactional
    public Maintenance affecterMaintenanceAVehicule(Long idMaintenance, Long idVehicule) {
        Maintenance maintenance = maintenanceRepository.findById(idMaintenance)
                .orElseThrow(() -> new IllegalArgumentException("Maintenance introuvable : " + idMaintenance));
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable : " + idVehicule));
        maintenance.setVehicule(vehicule);
        return maintenanceRepository.save(maintenance);
    }

    @Override
    @Transactional
    public Maintenance desaffecterMaintenanceDeVehicule(Long idMaintenance) {
        Maintenance maintenance = maintenanceRepository.findById(idMaintenance)
                .orElseThrow(() -> new IllegalArgumentException("Maintenance introuvable : " + idMaintenance));
        maintenance.setVehicule(null);
        return maintenanceRepository.save(maintenance);
    }
}
