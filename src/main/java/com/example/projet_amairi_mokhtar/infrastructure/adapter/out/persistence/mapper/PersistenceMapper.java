package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.mapper;

import com.example.projet_amairi_mokhtar.domain.model.*;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper entre entités JPA et modèles de domaine
 */
@Component
public class PersistenceMapper {

    // Client mappings
    public ClientJpaEntity toJpaEntity(Client domain) {
        if (domain == null) return null;
        
        ClientJpaEntity entity = ClientJpaEntity.builder()
                .id(domain.getId())
                .nom(domain.getNom())
                .prenom(domain.getPrenom())
                .adresse(domain.getAdresse())
                .codePostal(domain.getCodePostal())
                .ville(domain.getVille())
                .telephone(domain.getTelephone())
                .build();
                
        if (domain.getConseiller() != null) {
            entity.setConseiller(toJpaEntity(domain.getConseiller()));
        }
        
        return entity;
    }

    public Client toDomain(ClientJpaEntity entity) {
        if (entity == null) return null;
        
        return Client.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .adresse(entity.getAdresse())
                .codePostal(entity.getCodePostal())
                .ville(entity.getVille())
                .telephone(entity.getTelephone())
                .conseiller(entity.getConseiller() != null ? toDomain(entity.getConseiller()) : null)
                .comptes(entity.getComptes() != null ? 
                    entity.getComptes().stream().map(this::toDomain).collect(Collectors.toList()) : null)
                .cartesBancaires(entity.getCartesBancaires() != null ?
                    entity.getCartesBancaires().stream().map(this::toDomain).collect(Collectors.toList()) : null)
                .build();
    }

    // Conseiller mappings
    public ConseillerJpaEntity toJpaEntity(Conseiller domain) {
        if (domain == null) return null;
        
        return ConseillerJpaEntity.builder()
                .id(domain.getId())
                .nom(domain.getNom())
                .prenom(domain.getPrenom())
                .build();
    }

    public Conseiller toDomain(ConseillerJpaEntity entity) {
        if (entity == null) return null;
        
        return Conseiller.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .build();
    }

    // Compte mappings
    public CompteJpaEntity toJpaEntity(Compte domain) {
        if (domain == null) return null;
        
        if (domain instanceof CompteCourant) {
            CompteCourant cc = (CompteCourant) domain;
            return CompteCourantJpaEntity.builder()
                    .id(cc.getId())
                    .numeroCompte(cc.getNumeroCompte())
                    .solde(cc.getSolde())
                    .dateOuverture(cc.getDateOuverture())
                    .decouvertAutorise(cc.getDecouvertAutorise())
                    .build();
        } else if (domain instanceof CompteEpargne) {
            CompteEpargne ce = (CompteEpargne) domain;
            return CompteEpargneJpaEntity.builder()
                    .id(ce.getId())
                    .numeroCompte(ce.getNumeroCompte())
                    .solde(ce.getSolde())
                    .dateOuverture(ce.getDateOuverture())
                    .tauxRemuneration(ce.getTauxRemuneration())
                    .build();
        }
        
        return null;
    }

    public Compte toDomain(CompteJpaEntity entity) {
        if (entity == null) return null;
        
        if (entity instanceof CompteCourantJpaEntity) {
            CompteCourantJpaEntity cc = (CompteCourantJpaEntity) entity;
            return CompteCourant.builder()
                    .id(cc.getId())
                    .numeroCompte(cc.getNumeroCompte())
                    .solde(cc.getSolde())
                    .dateOuverture(cc.getDateOuverture())
                    .decouvertAutorise(cc.getDecouvertAutorise())
                    .build();
        } else if (entity instanceof CompteEpargneJpaEntity) {
            CompteEpargneJpaEntity ce = (CompteEpargneJpaEntity) entity;
            return CompteEpargne.builder()
                    .id(ce.getId())
                    .numeroCompte(ce.getNumeroCompte())
                    .solde(ce.getSolde())
                    .dateOuverture(ce.getDateOuverture())
                    .tauxRemuneration(ce.getTauxRemuneration())
                    .build();
        }
        
        return null;
    }

    // CarteBancaire mappings
    public CarteBancaireJpaEntity toJpaEntity(CarteBancaire domain) {
        if (domain == null) return null;
        
        return CarteBancaireJpaEntity.builder()
                .id(domain.getId())
                .numero(domain.getNumero())
                .type(domain.getType())
                .active(domain.isActive())
                .build();
    }

    public CarteBancaire toDomain(CarteBancaireJpaEntity entity) {
        if (entity == null) return null;
        
        return CarteBancaire.builder()
                .id(entity.getId())
                .numero(entity.getNumero())
                .type(entity.getType())
                .active(entity.isActive())
                .build();
    }
}
