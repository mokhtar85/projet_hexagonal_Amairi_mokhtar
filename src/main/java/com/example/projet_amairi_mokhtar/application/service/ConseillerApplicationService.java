package com.example.projet_amairi_mokhtar.application.service;

import com.example.projet_amairi_mokhtar.domain.port.in.ManageConseillerUseCase;
import com.example.projet_amairi_mokhtar.dto.ConseillerCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ConseillerDTO;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ConseillerJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.ConseillerJpaRepository;
import com.example.projet_amairi_mokhtar.mapper.ConseillerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service d'application pour la gestion des conseillers
 * Implémente le use case ManageConseillerUseCase
 */
@Service
@RequiredArgsConstructor
public class ConseillerApplicationService implements ManageConseillerUseCase {

    private final ConseillerJpaRepository conseillerJpaRepository;
    private final ConseillerMapper conseillerMapper;

    @Override
    public ConseillerDTO createConseiller(ConseillerCreateDTO createDTO) {
        ConseillerJpaEntity conseiller = conseillerMapper.toEntity(createDTO);
        ConseillerJpaEntity savedConseiller = conseillerJpaRepository.save(conseiller);
        return conseillerMapper.toDto(savedConseiller);
    }

    @Override
    public List<ConseillerDTO> getAllConseillers() {
        return conseillerJpaRepository.findAll()
                .stream()
                .map(conseillerMapper::toDto)
                .collect(Collectors.toList());
    }
}
