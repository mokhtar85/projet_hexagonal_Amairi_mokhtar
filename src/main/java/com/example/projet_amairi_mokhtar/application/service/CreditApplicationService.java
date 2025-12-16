package com.example.projet_amairi_mokhtar.application.service;

import com.example.projet_amairi_mokhtar.domain.port.in.SimulerCreditUseCase;
import org.springframework.stereotype.Service;

/**
 * Service d'application pour la simulation de crédit
 * Implémente le use case SimulerCreditUseCase
 */
@Service
public class CreditApplicationService implements SimulerCreditUseCase {

    @Override
    public double simulerMensualite(double montant, double tauxAnnuel, int dureeMois) {
        double tauxMensuel = (tauxAnnuel / 100) / 12;
        double mensualite = (montant * tauxMensuel) / (1 - Math.pow(1 + tauxMensuel, -dureeMois));
        return Math.round(mensualite * 100.0) / 100.0;
    }
}
