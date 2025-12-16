package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence;

import com.example.projet_amairi_mokhtar.domain.model.Conseiller;
import com.example.projet_amairi_mokhtar.domain.port.out.ConseillerRepositoryPort;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ConseillerJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.mapper.PersistenceMapper;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.ConseillerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptateur de persistance pour Conseiller
 * Implémente le port de sortie ConseillerRepositoryPort
 */
@Component
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerRepositoryPort {

    private final ConseillerJpaRepository conseillerJpaRepository;
    private final PersistenceMapper persistenceMapper;

    @Override
    public Conseiller save(Conseiller conseiller) {
        ConseillerJpaEntity entity = persistenceMapper.toJpaEntity(conseiller);
        ConseillerJpaEntity savedEntity = conseillerJpaRepository.save(entity);
        return persistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return conseillerJpaRepository.findById(id)
                .map(persistenceMapper::toDomain);
    }

    @Override
    public List<Conseiller> findAll() {
        return conseillerJpaRepository.findAll().stream()
                .map(persistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        return conseillerJpaRepository.existsById(id);
    }
}
