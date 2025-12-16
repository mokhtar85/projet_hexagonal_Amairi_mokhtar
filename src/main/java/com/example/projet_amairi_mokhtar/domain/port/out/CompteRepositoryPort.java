package com.example.projet_amairi_mokhtar.domain.port.out;

import com.example.projet_amairi_mokhtar.domain.model.Compte;

import java.util.Optional;

/**
 * Port de sortie pour la persistance des comptes
 */
public interface CompteRepositoryPort {

    Compte save(Compte compte);
    
    Optional<Compte> findById(Long id);
    
    boolean existsById(Long id);
}
