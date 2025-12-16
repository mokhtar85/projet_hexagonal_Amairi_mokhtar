package com.example.projet_amairi_mokhtar.domain.port.in;

/**
 * Port d'entrée pour les virements
 * Use Case : Effectuer un virement entre comptes
 */
public interface EffectuerVirementUseCase {

    void effectuerVirement(Long idSource, Long idDest, double montant);
}
