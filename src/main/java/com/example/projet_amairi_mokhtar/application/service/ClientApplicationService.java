package com.example.projet_amairi_mokhtar.application.service;

import com.example.projet_amairi_mokhtar.domain.model.CarteBancaire;
import com.example.projet_amairi_mokhtar.domain.model.Client;
import com.example.projet_amairi_mokhtar.domain.model.Compte;
import com.example.projet_amairi_mokhtar.domain.model.Conseiller;
import com.example.projet_amairi_mokhtar.domain.port.in.ManageClientUseCase;
import com.example.projet_amairi_mokhtar.domain.port.out.CarteBancaireRepositoryPort;
import com.example.projet_amairi_mokhtar.domain.port.out.ClientRepositoryPort;
import com.example.projet_amairi_mokhtar.domain.port.out.ConseillerRepositoryPort;
import com.example.projet_amairi_mokhtar.dto.ClientCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ClientUpdateDTO;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ConseillerJpaEntity;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.CarteBancaireJpaRepository;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.ClientJpaRepository;
import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository.ConseillerJpaRepository;
import com.example.projet_amairi_mokhtar.mapper.ClientMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service d'application pour la gestion des clients
 * Implémente le use case ManageClientUseCase
 */
@Service
@RequiredArgsConstructor
public class ClientApplicationService implements ManageClientUseCase {

    // Utilisation temporaire des repositories JPA pour simplifier la migration progressive
    private final ClientJpaRepository clientJpaRepository;
    private final ConseillerJpaRepository conseillerJpaRepository;
    private final CarteBancaireJpaRepository carteBancaireJpaRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientCreateDTO createClient(ClientCreateDTO clientCreateDTO) {
        ConseillerJpaEntity conseiller = null;
        if (clientCreateDTO.getConseillerId() != null) {
            conseiller = conseillerJpaRepository.findById(clientCreateDTO.getConseillerId())
                    .orElseThrow(() -> new EntityNotFoundException("Conseiller non trouvé"));

            if (conseiller.getClients().size() >= 10) {
                throw new RuntimeException("Ce conseiller a atteint son quota maximum de 10 clients.");
            }
        }

        ClientJpaEntity client = clientMapper.toEntity(clientCreateDTO, conseiller);
        ClientJpaEntity savedClient = clientJpaRepository.save(client);

        return clientMapper.toDto(savedClient);
    }

    @Override
    public ClientCreateDTO updateClient(Long id, ClientUpdateDTO clientUpdateDTO) {
        ClientJpaEntity existingClient = clientJpaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable"));

        existingClient.setNom(clientUpdateDTO.getNom());
        existingClient.setPrenom(clientUpdateDTO.getPrenom());
        existingClient.setAdresse(clientUpdateDTO.getAdresse());
        existingClient.setVille(clientUpdateDTO.getVille());
        existingClient.setTelephone(clientUpdateDTO.getTelephone());

        ClientJpaEntity updatedClient = clientJpaRepository.save(existingClient);
        return clientMapper.toDto(updatedClient);
    }

    @Override
    public ClientCreateDTO getClient(Long id) {
        ClientJpaEntity client = clientJpaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable avec l'id : " + id));
        return clientMapper.toDto(client);
    }

    @Override
    public List<ClientCreateDTO> getAllClients() {
        return clientJpaRepository.findAll().stream()
                .map(clientMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteClient(Long id) {
        ClientJpaEntity client = clientJpaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client introuvable"));
                
        if (client.getComptes() != null) {
            for (var compte : client.getComptes()) {
                if (compte.getSolde() < 0) {
                    throw new RuntimeException("Impossible de supprimer le client : Le compte "
                            + compte.getNumeroCompte() + " est débiteur de " + compte.getSolde() + "€.");
                }
            }
        }
        
        if (client.getCartesBancaires() != null) {
            for (var carte : client.getCartesBancaires()) {
                carte.setActive(false);
                carte.setClient(null);
                carteBancaireJpaRepository.save(carte);
            }
        }
        
        clientJpaRepository.delete(client);
    }
}
