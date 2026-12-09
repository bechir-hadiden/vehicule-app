package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Contrat;
import com.example.projetSI.projetSI.service.IContratService;
import com.example.projetSI.projetSI.web.dto.ContratDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Contrats (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/contrat")
@CrossOrigin(origins = "*")
public class ContratDtoRestController {

    private final IContratService contratService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les contrats (DTO)")
    @GetMapping
    public List<ContratDTO> getAll() {
        return contratService.retrieveAllContrats().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) contrat par ID (DTO)")
    @GetMapping("/{id}")
    public ContratDTO getById(@PathVariable Long id) {
        return mapper.toDTO(contratService.retrieveContrat(id));
    }

    @Operation(summary = "Créer un(e) contrat avec validation (DTO)")
    @PostMapping
    public ContratDTO create(@Valid @RequestBody ContratDTO dto) {
        Contrat entity = mapper.toEntity(dto);
        return mapper.toDTO(contratService.addContrat(entity));
    }

    @Operation(summary = "Modifier un(e) contrat avec validation (DTO)")
    @PutMapping
    public ContratDTO update(@Valid @RequestBody ContratDTO dto) {
        Contrat entity = mapper.toEntity(dto);
        return mapper.toDTO(contratService.modifyContrat(entity));
    }

    @Operation(summary = "Supprimer un(e) contrat par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        contratService.removeContrat(id);
    }
}
