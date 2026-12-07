package com.example.projetSI.projetSI.repository;

import com.example.projetSI.projetSI.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByNom(String nom);

    // TP 1 - Partie I : Recherches simples
    List<Agence> findByVille(String ville);

    // TP 1 - Partie II : Recherches partielles
    List<Agence> findByNomEndingWith(String suffixe);
}
