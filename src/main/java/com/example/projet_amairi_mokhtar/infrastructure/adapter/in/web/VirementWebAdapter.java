package com.example.projet_amairi_mokhtar.infrastructure.adapter.in.web;

import com.example.projet_amairi_mokhtar.domain.port.in.EffectuerVirementUseCase;
import com.example.projet_amairi_mokhtar.dto.VirementDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Adaptateur d'entrée REST pour les virements
 * Utilise le use case EffectuerVirementUseCase
 */
@RestController
@RequestMapping("/api/operations")
@RequiredArgsConstructor
public class VirementWebAdapter {

    private final EffectuerVirementUseCase effectuerVirementUseCase;

    @PostMapping("/virements")
    public ResponseEntity<String> effectuerVirement(@Valid @RequestBody VirementDTO virementDTO) {
        effectuerVirementUseCase.effectuerVirement(
                virementDTO.getIdCompteSource(),
                virementDTO.getIdCompteDestination(),
                virementDTO.getMontant()
        );
        return ResponseEntity.ok("Virement effectué avec succès.");
    }
}
