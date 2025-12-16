package com.example.projet_amairi_mokhtar.domain.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class CompteCourant extends Compte {

    private double decouvertAutorise = 1000.0;
}
