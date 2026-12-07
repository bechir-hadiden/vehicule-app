package com.example.projetSI.projetSI.service;

import com.example.projetSI.projetSI.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(Long reservationId);
    Reservation addReservation(Reservation reservation);
    Reservation modifyReservation(Reservation reservation);
    void removeReservation(Long reservationId);

    // TP 1 - Partie V
    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);

    // TP 2 - Requêtes JPQL
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();

    // Affectation et Désaffectation
    Reservation affecterReservationAClientEtVehicule(Long idReservation, Long idClient, Long idVehicule);
    Reservation desaffecterReservation(Long idReservation);
}
