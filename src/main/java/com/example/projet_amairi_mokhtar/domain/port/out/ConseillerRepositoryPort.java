package com.example.projet_amairi_mokhtar.domain.port.out;

import com.example.projet_amairi_mokhtar.domain.model.Conseiller;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie pour la persistance des conseillers
 */
public interface ConseillerRepositoryPort {

    Conseiller save(Conseiller conseiller);
    
    Optional<Conseiller> findById(Long id);
    
    List<Conseiller> findAll();
    
    boolean existsById(Long id);
}
