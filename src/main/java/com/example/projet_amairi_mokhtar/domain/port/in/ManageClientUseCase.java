package com.example.projet_amairi_mokhtar.domain.port.in;

import com.example.projet_amairi_mokhtar.dto.ClientCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ClientUpdateDTO;

import java.util.List;

/**
 * Port d'entrée pour la gestion des clients
 * Use Case : Gérer les clients
 */
public interface ManageClientUseCase {

    ClientCreateDTO createClient(ClientCreateDTO clientCreateDTO);
    
    ClientCreateDTO updateClient(Long id, ClientUpdateDTO clientUpdateDTO);
    
    ClientCreateDTO getClient(Long id);
    
    List<ClientCreateDTO> getAllClients();
    
    void deleteClient(Long id);
}
