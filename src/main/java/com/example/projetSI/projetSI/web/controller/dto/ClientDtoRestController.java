package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Client;
import com.example.projetSI.projetSI.service.IClientService;
import com.example.projetSI.projetSI.web.dto.ClientDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Clients (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/client")
@CrossOrigin(origins = "*")
public class ClientDtoRestController {

    private final IClientService clientService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les clients (DTO)")
    @GetMapping
    public List<ClientDTO> getAll() {
        return clientService.retrieveAllClients().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) client par ID (DTO)")
    @GetMapping("/{id}")
    public ClientDTO getById(@PathVariable Long id) {
        return mapper.toDTO(clientService.retrieveClient(id));
    }

    @Operation(summary = "Créer un(e) client avec validation (DTO)")
    @PostMapping
    public ClientDTO create(@Valid @RequestBody ClientDTO dto) {
        Client entity = mapper.toEntity(dto);
        return mapper.toDTO(clientService.addClient(entity));
    }

    @Operation(summary = "Modifier un(e) client avec validation (DTO)")
    @PutMapping
    public ClientDTO update(@Valid @RequestBody ClientDTO dto) {
        Client entity = mapper.toEntity(dto);
        return mapper.toDTO(clientService.modifyClient(entity));
    }

    @Operation(summary = "Supprimer un(e) client par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clientService.removeClient(id);
    }
}
