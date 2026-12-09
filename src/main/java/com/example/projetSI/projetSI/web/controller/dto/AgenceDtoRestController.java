package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Agence;
import com.example.projetSI.projetSI.service.IAgenceService;
import com.example.projetSI.projetSI.web.dto.AgenceDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Agences (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/agence")
@CrossOrigin(origins = "*")
public class AgenceDtoRestController {

    private final IAgenceService agenceService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les agences (DTO)")
    @GetMapping
    public List<AgenceDTO> getAll() {
        return agenceService.retrieveAllAgences().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) agence par ID (DTO)")
    @GetMapping("/{id}")
    public AgenceDTO getById(@PathVariable Long id) {
        return mapper.toDTO(agenceService.retrieveAgence(id));
    }

    @Operation(summary = "Créer un(e) agence avec validation (DTO)")
    @PostMapping
    public AgenceDTO create(@Valid @RequestBody AgenceDTO dto) {
        Agence entity = mapper.toEntity(dto);
        return mapper.toDTO(agenceService.addAgence(entity));
    }

    @Operation(summary = "Modifier un(e) agence avec validation (DTO)")
    @PutMapping
    public AgenceDTO update(@Valid @RequestBody AgenceDTO dto) {
        Agence entity = mapper.toEntity(dto);
        return mapper.toDTO(agenceService.modifyAgence(entity));
    }

    @Operation(summary = "Supprimer un(e) agence par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.removeAgence(id);
    }
}
