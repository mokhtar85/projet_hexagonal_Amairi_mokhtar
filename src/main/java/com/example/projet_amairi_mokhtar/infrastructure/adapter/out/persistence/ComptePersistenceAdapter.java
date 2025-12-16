package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence;

import com.example.projet_amairi_mokhtar.domain.model.Compte;
import com.example.projet_amairi_mokhtar.domain.port.out.CompteRepositoryPort;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.mapper.PersistenceMapper;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.CompteJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adaptateur de persistance pour Compte
 * Implémente le port de sortie CompteRepositoryPort
 */
@Component
@RequiredArgsConstructor
public class ComptePersistenceAdapter implements CompteRepositoryPort {

    private final CompteJpaRepository compteJpaRepository;
    private final PersistenceMapper persistenceMapper;

    @Override
    public Compte save(Compte compte) {
        CompteJpaEntity entity = persistenceMapper.toJpaEntity(compte);
        CompteJpaEntity savedEntity = compteJpaRepository.save(entity);
        return persistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Compte> findById(Long id) {
        return compteJpaRepository.findById(id)
                .map(persistenceMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return compteJpaRepository.existsById(id);
    }
}
