package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence;

import com.example.projet_amairi_mokhtar.domain.model.Client;
import com.example.projet_amairi_mokhtar.domain.port.out.ClientRepositoryPort;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.mapper.PersistenceMapper;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.ClientJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptateur de persistance pour Client
 * Implémente le port de sortie ClientRepositoryPort
 */
@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientRepositoryPort {

    private final ClientJpaRepository clientJpaRepository;
    private final PersistenceMapper persistenceMapper;

    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = persistenceMapper.toJpaEntity(client);
        ClientJpaEntity savedEntity = clientJpaRepository.save(entity);
        return persistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id)
                .map(persistenceMapper::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return clientJpaRepository.findAll().stream()
                .map(persistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        clientJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return clientJpaRepository.existsById(id);
    }
}
