package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Reservation;
import com.example.projetSI.projetSI.service.IReservationService;
import com.example.projetSI.projetSI.web.dto.ReservationDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Réservations (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/reservation")
@CrossOrigin(origins = "*")
public class ReservationDtoRestController {

    private final IReservationService reservationService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les reservations (DTO)")
    @GetMapping
    public List<ReservationDTO> getAll() {
        return reservationService.retrieveAllReservations().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) reservation par ID (DTO)")
    @GetMapping("/{id}")
    public ReservationDTO getById(@PathVariable Long id) {
        return mapper.toDTO(reservationService.retrieveReservation(id));
    }

    @Operation(summary = "Créer un(e) reservation avec validation (DTO)")
    @PostMapping
    public ReservationDTO create(@Valid @RequestBody ReservationDTO dto) {
        Reservation entity = mapper.toEntity(dto);
        return mapper.toDTO(reservationService.addReservation(entity));
    }

    @Operation(summary = "Modifier un(e) reservation avec validation (DTO)")
    @PutMapping
    public ReservationDTO update(@Valid @RequestBody ReservationDTO dto) {
        Reservation entity = mapper.toEntity(dto);
        return mapper.toDTO(reservationService.modifyReservation(entity));
    }

    @Operation(summary = "Supprimer un(e) reservation par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.removeReservation(id);
    }
}
