package com.example.projet_amairi_mokhtar.domain.port.in;

/**
 * Port d'entrée pour la simulation de crédit
 * Use Case : Simuler le calcul de mensualités d'un crédit
 */
public interface SimulerCreditUseCase {

    double simulerMensualite(double montant, double tauxAnnuel, int dureeMois);
}
