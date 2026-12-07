package com.example.projetSI.projetSI.web.controller;

import com.example.projetSI.projetSI.domain.Reservation;
import com.example.projetSI.projetSI.service.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion Réservations", description = "Gestion des operations CRUD pour l'entite Reservation")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
@CrossOrigin(origins = "*")
public class ReservationRestController {

    private final IReservationService reservationService;

    @Operation(summary = "Recuperer tous les reservations", description = "Permet de recuperer la liste complete de toutes les entites Reservation en base de donnees")
    @GetMapping({"/retrieve-all-reservations", ""})
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    @Operation(summary = "Recuperer un(e) reservation par son identifiant", description = "Permet de recuperer un(e) Reservation grace a son ID unique")
    @GetMapping({"/retrieve-reservation/{reservation-id}", "/{reservation-id}"} )
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationService.retrieveReservation(reservationId);
    }

    @Operation(summary = "Ajouter un(e) nouveau(elle) reservation", description = "Permet d'ajouter et d'enregistrer un(e) nouvel(le) Reservation dans la base")
    @PostMapping({"/add-reservation", ""})
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @Operation(summary = "Modifier un(e) reservation", description = "Permet de mettre a jour les informations d'un(e) Reservation existant(e)")
    @PutMapping({"/modify-reservation", ""})
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.modifyReservation(reservation);
    }

    @Operation(summary = "Supprimer un(e) reservation par son identifiant", description = "Permet de supprimer un(e) Reservation de la base a partir de son ID")
    @DeleteMapping({"/remove-reservation/{reservation-id}", "/{reservation-id}"} )
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.removeReservation(reservationId);
    }

    @Operation(summary = "Supprimer un(e) reservation via parametre de requete", description = "Suppression alternative par Query Param (ex: ?reservationId=1)")
    @DeleteMapping("/remove-reservation")
    public void removeReservationByParam(@RequestParam(value = "reservationId", required = false) Long paramId,
                                   @RequestParam(value = "reservation-id", required = false) Long pathParamId,
                                   @RequestParam(value = "id", required = false) Long genericId) {
        Long targetId = paramId != null ? paramId : (pathParamId != null ? pathParamId : genericId);
        if (targetId != null) {
            reservationService.removeReservation(targetId);
        }
    }

    // --- TP 1 - Partie V : Dates ---

    @Operation(summary = "Scénario 14 : Réservations avec dateDebut après une date", description = "Rechercher les réservations dont la date de début est postérieure à une date donnée (YYYY-MM-DD)")
    @GetMapping("/search/debut-apres")
    public List<Reservation> findByDateDebutAfter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutAfter(date);
    }

    @Operation(summary = "Scénario 15 : Réservations avec dateFin avant une date", description = "Rechercher les réservations dont la date de fin est antérieure à une date donnée (YYYY-MM-DD)")
    @GetMapping("/search/fin-avant")
    public List<Reservation> findByDateFinBefore(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinBefore(date);
    }

    // --- TP 2 : Requêtes JPQL ---

    @Operation(summary = "TP2 : Réservations d'un client", description = "Afficher les réservations effectuées par un client donné (JPQL)")
    @GetMapping("/by-client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(summary = "TP2 : Compter les réservations par client", description = "Compter le nombre de réservations effectuées par chaque client (JPQL)")
    @GetMapping("/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    // --- Affectation & Désaffectation ---

    @Operation(summary = "Affecter une réservation à un client et un véhicule", description = "Associe une réservation existante à un client et un véhicule")
    @PutMapping("/affecter/{idReservation}/{idClient}/{idVehicule}")
    public Reservation affecterReservation(
            @PathVariable Long idReservation,
            @PathVariable Long idClient,
            @PathVariable Long idVehicule) {
        return reservationService.affecterReservationAClientEtVehicule(idReservation, idClient, idVehicule);
    }

    @Operation(summary = "Désaffecter une réservation", description = "Supprime les liens client et véhicule d'une réservation")
    @PutMapping("/desaffecter/{idReservation}")
    public Reservation desaffecterReservation(@PathVariable Long idReservation) {
        return reservationService.desaffecterReservation(idReservation);
    }
}
