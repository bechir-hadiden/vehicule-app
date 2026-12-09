package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Maintenance;
import com.example.projetSI.projetSI.service.IMaintenanceService;
import com.example.projetSI.projetSI.web.dto.MaintenanceDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Maintenances (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/maintenance")
@CrossOrigin(origins = "*")
public class MaintenanceDtoRestController {

    private final IMaintenanceService maintenanceService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les maintenances (DTO)")
    @GetMapping
    public List<MaintenanceDTO> getAll() {
        return maintenanceService.retrieveAllMaintenances().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) maintenance par ID (DTO)")
    @GetMapping("/{id}")
    public MaintenanceDTO getById(@PathVariable Long id) {
        return mapper.toDTO(maintenanceService.retrieveMaintenance(id));
    }

    @Operation(summary = "Créer un(e) maintenance avec validation (DTO)")
    @PostMapping
    public MaintenanceDTO create(@Valid @RequestBody MaintenanceDTO dto) {
        Maintenance entity = mapper.toEntity(dto);
        return mapper.toDTO(maintenanceService.addMaintenance(entity));
    }

    @Operation(summary = "Modifier un(e) maintenance avec validation (DTO)")
    @PutMapping
    public MaintenanceDTO update(@Valid @RequestBody MaintenanceDTO dto) {
        Maintenance entity = mapper.toEntity(dto);
        return mapper.toDTO(maintenanceService.modifyMaintenance(entity));
    }

    @Operation(summary = "Supprimer un(e) maintenance par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        maintenanceService.removeMaintenance(id);
    }
}
