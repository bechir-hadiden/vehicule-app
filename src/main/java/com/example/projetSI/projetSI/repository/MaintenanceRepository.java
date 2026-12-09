package com.example.projetSI.projetSI.repository;

import com.example.projetSI.projetSI.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    List<Maintenance> findByVehicule_IdVehicule(Long idVehicule);

    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
