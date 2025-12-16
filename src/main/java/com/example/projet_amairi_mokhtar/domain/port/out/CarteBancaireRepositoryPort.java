package com.example.projet_amairi_mokhtar.domain.port.out;

import com.example.projet_amairi_mokhtar.domain.model.CarteBancaire;

import java.util.Optional;

/**
 * Port de sortie pour la persistance des cartes bancaires
 */
public interface CarteBancaireRepositoryPort {

    CarteBancaire save(CarteBancaire carte);
    
    Optional<CarteBancaire> findById(Long id);
}
