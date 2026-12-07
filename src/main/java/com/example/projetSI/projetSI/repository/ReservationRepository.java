package com.example.projetSI.projetSI.repository;

import com.example.projetSI.projetSI.domain.Reservation;
import com.example.projetSI.projetSI.domain.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient_IdClient(Long idClient);
    List<Reservation> findByVehicule_IdVehicule(Long idVehicule);
    List<Reservation> findByStatut(StatutReservation statut);

    // TP 1 - Partie V : Dates, valeurs nulles et booléens
    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);

    // TP 2 - Requêtes JPQL
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
