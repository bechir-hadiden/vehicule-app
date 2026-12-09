package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Vehicule;
import com.example.projetSI.projetSI.service.IVehiculeService;
import com.example.projetSI.projetSI.web.dto.VehiculeDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Véhicules (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/vehicule")
@CrossOrigin(origins = "*")
public class VehiculeDtoRestController {

    private final IVehiculeService vehiculeService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les vehicules (DTO)")
    @GetMapping
    public List<VehiculeDTO> getAll() {
        return vehiculeService.retrieveAllVehicules().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) vehicule par ID (DTO)")
    @GetMapping("/{id}")
    public VehiculeDTO getById(@PathVariable Long id) {
        return mapper.toDTO(vehiculeService.retrieveVehicule(id));
    }

    @Operation(summary = "Créer un(e) vehicule avec validation (DTO)")
    @PostMapping
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        Vehicule entity = mapper.toEntity(dto);
        return mapper.toDTO(vehiculeService.addVehicule(entity));
    }

    @Operation(summary = "Modifier un(e) vehicule avec validation (DTO)")
    @PutMapping
    public VehiculeDTO update(@Valid @RequestBody VehiculeDTO dto) {
        Vehicule entity = mapper.toEntity(dto);
        return mapper.toDTO(vehiculeService.modifyVehicule(entity));
    }

    @Operation(summary = "Supprimer un(e) vehicule par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.removeVehicule(id);
    }
}
