package com.example.projet_amairi_mokhtar.domain.port.in;

import com.example.projet_amairi_mokhtar.dto.ConseillerCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ConseillerDTO;

import java.util.List;

/**
 * Port d'entrée pour la gestion des conseillers
 * Use Case : Gérer les conseillers
 */
public interface ManageConseillerUseCase {

    ConseillerDTO createConseiller(ConseillerCreateDTO createDTO);
    
    List<ConseillerDTO> getAllConseillers();
}
