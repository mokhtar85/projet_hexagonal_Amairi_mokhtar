package com.example.projet_amairi_mokhtar.domain.port.out;

import com.example.projet_amairi_mokhtar.domain.model.Client;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie pour la persistance des clients
 */
public interface ClientRepositoryPort {

    Client save(Client client);
    
    Optional<Client> findById(Long id);
    
    List<Client> findAll();
    
    void deleteById(Long id);
    
    boolean existsById(Long id);
}
