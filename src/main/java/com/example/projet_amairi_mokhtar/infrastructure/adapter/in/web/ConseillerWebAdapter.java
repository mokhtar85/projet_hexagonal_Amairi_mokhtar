package com.example.projet_amairi_mokhtar.infrastructure.adapter.in.web;

import com.example.projet_amairi_mokhtar.domain.port.in.ManageConseillerUseCase;
import com.example.projet_amairi_mokhtar.dto.ConseillerCreateDTO;
import com.example.projet_amairi_mokhtar.dto.ConseillerDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Adaptateur d'entrée REST pour la gestion des conseillers
 * Utilise le use case ManageConseillerUseCase
 */
@RestController
@RequestMapping("/api/conseillers")
@RequiredArgsConstructor
public class ConseillerWebAdapter {

    private final ManageConseillerUseCase manageConseillerUseCase;

    @PostMapping
    public ResponseEntity<ConseillerDTO> createConseiller(@Valid @RequestBody ConseillerCreateDTO createDTO) {
        ConseillerDTO conseiller = manageConseillerUseCase.createConseiller(createDTO);
        return new ResponseEntity<>(conseiller, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ConseillerDTO>> getAllConseillers() {
        List<ConseillerDTO> conseillers = manageConseillerUseCase.getAllConseillers();
        return ResponseEntity.ok(conseillers);
    }
}
