package com.example.projet_amairi_mokhtar.mapper;

import com.example.projet_amairi_mokhtar.dto.ClientCreateDTO;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ConseillerJpaEntity;

import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public ClientCreateDTO toDto(ClientJpaEntity client) {
        if (client == null) return null;

        return ClientCreateDTO.builder()
                .id(client.getId())
                .nom(client.getNom())
                .prenom(client.getPrenom())
                .adresse(client.getAdresse())
                .codePostal(client.getCodePostal())
                .ville(client.getVille())
                .telephone(client.getTelephone())
                .conseillerId(client.getConseiller() != null ? client.getConseiller().getId() : null)
                .build();
    }

    public ClientJpaEntity toEntity(ClientCreateDTO dto, ConseillerJpaEntity conseiller) {
        if (dto == null) return null;

        return ClientJpaEntity.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .adresse(dto.getAdresse())
                .codePostal(dto.getCodePostal())
                .ville(dto.getVille())
                .telephone(dto.getTelephone())
                .conseiller(conseiller)
                .build();
    }
}