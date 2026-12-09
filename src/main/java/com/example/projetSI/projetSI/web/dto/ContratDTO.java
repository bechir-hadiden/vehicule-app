package com.example.projetSI.projetSI.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    private Long idContrat;
    private LocalDate dateSignature;
    private Double montantTotal;
    private Boolean valide;
    private Long idReservation;
}
