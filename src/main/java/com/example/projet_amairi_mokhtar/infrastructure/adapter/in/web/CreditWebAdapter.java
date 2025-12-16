package com.example.projet_amairi_mokhtar.infrastructure.adapter.in.web;

import com.example.projet_amairi_mokhtar.domain.port.in.SimulerCreditUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Adaptateur d'entrée REST pour la simulation de crédit
 * Utilise le use case SimulerCreditUseCase
 */
@RestController
@RequestMapping("/api/credits")
@RequiredArgsConstructor
public class CreditWebAdapter {

    private final SimulerCreditUseCase simulerCreditUseCase;

    @GetMapping("/simuler")
    public ResponseEntity<Double> simulerMensualite(
            @RequestParam double montant,
            @RequestParam double tauxAnnuel,
            @RequestParam int dureeMois) {
        
        double mensualite = simulerCreditUseCase.simulerMensualite(montant, tauxAnnuel, dureeMois);
        return ResponseEntity.ok(mensualite);
    }
}
