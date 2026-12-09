package com.example.projetSI.projetSI.repository;

import com.example.projetSI.projetSI.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByNom(String nom);

    List<Agence> findByVille(String ville);

    List<Agence> findByNomEndingWith(String suffixe);
}
