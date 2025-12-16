package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@NoArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@DiscriminatorValue("COURANT")
public class CompteCourantJpaEntity extends CompteJpaEntity {

    private double decouvertAutorise = 1000.0;
}
