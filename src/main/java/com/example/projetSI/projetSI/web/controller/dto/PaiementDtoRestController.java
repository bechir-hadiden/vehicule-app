package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Paiement;
import com.example.projetSI.projetSI.service.IPaiementService;
import com.example.projetSI.projetSI.web.dto.PaiementDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Paiements (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/paiement")
@CrossOrigin(origins = "*")
public class PaiementDtoRestController {

    private final IPaiementService paiementService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les paiements (DTO)")
    @GetMapping
    public List<PaiementDTO> getAll() {
        return paiementService.retrieveAllPaiements().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) paiement par ID (DTO)")
    @GetMapping("/{id}")
    public PaiementDTO getById(@PathVariable Long id) {
        return mapper.toDTO(paiementService.retrievePaiement(id));
    }

    @Operation(summary = "Créer un(e) paiement avec validation (DTO)")
    @PostMapping
    public PaiementDTO create(@Valid @RequestBody PaiementDTO dto) {
        Paiement entity = mapper.toEntity(dto);
        return mapper.toDTO(paiementService.addPaiement(entity));
    }

    @Operation(summary = "Modifier un(e) paiement avec validation (DTO)")
    @PutMapping
    public PaiementDTO update(@Valid @RequestBody PaiementDTO dto) {
        Paiement entity = mapper.toEntity(dto);
        return mapper.toDTO(paiementService.modifyPaiement(entity));
    }

    @Operation(summary = "Supprimer un(e) paiement par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        paiementService.removePaiement(id);
    }
}
