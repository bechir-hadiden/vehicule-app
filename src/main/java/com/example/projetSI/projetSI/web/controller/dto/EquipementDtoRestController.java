package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Equipement;
import com.example.projetSI.projetSI.service.IEquipementService;
import com.example.projetSI.projetSI.web.dto.EquipementDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Équipements (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/equipement")
@CrossOrigin(origins = "*")
public class EquipementDtoRestController {

    private final IEquipementService equipementService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les equipements (DTO)")
    @GetMapping
    public List<EquipementDTO> getAll() {
        return equipementService.retrieveAllEquipements().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) equipement par ID (DTO)")
    @GetMapping("/{id}")
    public EquipementDTO getById(@PathVariable Long id) {
        return mapper.toDTO(equipementService.retrieveEquipement(id));
    }

    @Operation(summary = "Créer un(e) equipement avec validation (DTO)")
    @PostMapping
    public EquipementDTO create(@Valid @RequestBody EquipementDTO dto) {
        Equipement entity = mapper.toEntity(dto);
        return mapper.toDTO(equipementService.addEquipement(entity));
    }

    @Operation(summary = "Modifier un(e) equipement avec validation (DTO)")
    @PutMapping
    public EquipementDTO update(@Valid @RequestBody EquipementDTO dto) {
        Equipement entity = mapper.toEntity(dto);
        return mapper.toDTO(equipementService.modifyEquipement(entity));
    }

    @Operation(summary = "Supprimer un(e) equipement par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.removeEquipement(id);
    }
}
