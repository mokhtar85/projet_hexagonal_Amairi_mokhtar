package com.example.projet_amairi_mokhtar.application.service;

import com.example.projet_amairi_mokhtar.domain.port.in.EffectuerVirementUseCase;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteCourantJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.CompteJpaRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Service d'application pour les virements
 * Implémente le use case EffectuerVirementUseCase
 */
@Service
@RequiredArgsConstructor
public class VirementApplicationService implements EffectuerVirementUseCase {

    private final CompteJpaRepository compteJpaRepository;

    @Override
    @Transactional
    public void effectuerVirement(Long idSource, Long idDest, double montant) {
        if (idSource.equals(idDest)) {
            throw new IllegalArgumentException("Impossible d'effectuer des virements pour le même compte.");
        }
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }

        CompteJpaEntity source = compteJpaRepository.findById(idSource)
                .orElseThrow(() -> new EntityNotFoundException("Compte source introuvable (ID: " + idSource + ")"));

        CompteJpaEntity destination = compteJpaRepository.findById(idDest)
                .orElseThrow(() -> new EntityNotFoundException("Compte destination introuvable (ID: " + idDest + ")"));

        double soldeDisponible = source.getSolde();

        if (source instanceof CompteCourantJpaEntity) {
            CompteCourantJpaEntity cc = (CompteCourantJpaEntity) source;
            soldeDisponible += cc.getDecouvertAutorise();
        }

        if (soldeDisponible < montant) {
            throw new RuntimeException("Solde insuffisant pour ce virement.");
        }

        source.setSolde(source.getSolde() - montant);
        destination.setSolde(destination.getSolde() + montant);

        compteJpaRepository.save(source);
        compteJpaRepository.save(destination);
    }
}
