package com.example.projet_amairi_mokhtar.infrastructure.adapter.in.web;

import com.example.projet_amairi_mokhtar.domain.port.in.ManageClientUseCase;
import com.example.projet_amairi_mokhtar.dto.ClientCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ClientUpdateDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Adaptateur d'entrée REST pour la gestion des clients
 * Utilise le use case ManageClientUseCase
 */
@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientWebAdapter {

    private final ManageClientUseCase manageClientUseCase;

    @PostMapping
    public ResponseEntity<ClientCreateDTO> createClient(@Valid @RequestBody ClientCreateDTO clientCreateDTO) {
        ClientCreateDTO createdClient = manageClientUseCase.createClient(clientCreateDTO);
        return new ResponseEntity<>(createdClient, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ClientCreateDTO>> getAllClients() {
        List<ClientCreateDTO> clients = manageClientUseCase.getAllClients();
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientCreateDTO> getClient(@PathVariable Long id) {
        ClientCreateDTO client = manageClientUseCase.getClient(id);
        return ResponseEntity.ok(client);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientCreateDTO> updateClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientUpdateDTO clientUpdateDTO) {
        ClientCreateDTO updatedClient = manageClientUseCase.updateClient(id, clientUpdateDTO);
        return ResponseEntity.ok(updatedClient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClient(@PathVariable Long id) {
        manageClientUseCase.deleteClient(id);
        return ResponseEntity.ok("Le client avec l'id " + id + " a été supprimé avec succès.");
    }
}
