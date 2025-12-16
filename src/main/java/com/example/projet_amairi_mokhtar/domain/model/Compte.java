package com.example.projet_amairi_mokhtar.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class Compte {

    private Long id;
    private String numeroCompte;
    private double solde;
    private LocalDate dateOuverture;
    private Client client;
}
