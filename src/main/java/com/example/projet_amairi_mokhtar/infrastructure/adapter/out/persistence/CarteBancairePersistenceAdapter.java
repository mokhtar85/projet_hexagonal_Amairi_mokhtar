package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence;

import com.example.projet_amairi_mokhtar.domain.model.CarteBancaire;
import com.example.projet_amairi_mokhtar.domain.port.out.CarteBancaireRepositoryPort;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CarteBancaireJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.mapper.PersistenceMapper;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.CarteBancaireJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adaptateur de persistance pour CarteBancaire
 * Implémente le port de sortie CarteBancaireRepositoryPort
 */
@Component
@RequiredArgsConstructor
public class CarteBancairePersistenceAdapter implements CarteBancaireRepositoryPort {

    private final CarteBancaireJpaRepository carteBancaireJpaRepository;
    private final PersistenceMapper persistenceMapper;

    @Override
    public CarteBancaire save(CarteBancaire carte) {
        CarteBancaireJpaEntity entity = persistenceMapper.toJpaEntity(carte);
        CarteBancaireJpaEntity savedEntity = carteBancaireJpaRepository.save(entity);
        return persistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<CarteBancaire> findById(Long id) {
        return carteBancaireJpaRepository.findById(id)
                .map(persistenceMapper::toDomain);
    }
}
