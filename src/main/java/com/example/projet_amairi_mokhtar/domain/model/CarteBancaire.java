package com.example.projet_amairi_mokhtar.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarteBancaire {

    private Long id;
    private String numero;
    private TypeCarte type;
    private boolean active = true;
    private Client client;
}
