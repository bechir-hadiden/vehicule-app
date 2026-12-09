package com.example.projetSI.projetSI.web.controller.dto;

import com.example.projetSI.projetSI.domain.Employe;
import com.example.projetSI.projetSI.service.IEmployeService;
import com.example.projetSI.projetSI.web.dto.EmployeDTO;
import com.example.projetSI.projetSI.web.dto.mapper.AutoLocMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Gestion Employés (DTO)", description = "Endpoints CRUD utilisant des DTOs et la validation Jakarta Bean Validation")
@RestController
@AllArgsConstructor
@RequestMapping("/api/dto/employe")
@CrossOrigin(origins = "*")
public class EmployeDtoRestController {

    private final IEmployeService employeService;
    private final AutoLocMapper mapper;

    @Operation(summary = "Récupérer tous les employes (DTO)")
    @GetMapping
    public List<EmployeDTO> getAll() {
        return employeService.retrieveAllEmployes().stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Récupérer un(e) employe par ID (DTO)")
    @GetMapping("/{id}")
    public EmployeDTO getById(@PathVariable Long id) {
        return mapper.toDTO(employeService.retrieveEmploye(id));
    }

    @Operation(summary = "Créer un(e) employe avec validation (DTO)")
    @PostMapping
    public EmployeDTO create(@Valid @RequestBody EmployeDTO dto) {
        Employe entity = mapper.toEntity(dto);
        return mapper.toDTO(employeService.addEmploye(entity));
    }

    @Operation(summary = "Modifier un(e) employe avec validation (DTO)")
    @PutMapping
    public EmployeDTO update(@Valid @RequestBody EmployeDTO dto) {
        Employe entity = mapper.toEntity(dto);
        return mapper.toDTO(employeService.modifyEmploye(entity));
    }

    @Operation(summary = "Supprimer un(e) employe par ID (DTO)")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeService.removeEmploye(id);
    }
}
