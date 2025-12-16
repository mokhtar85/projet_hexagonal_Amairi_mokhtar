package com.example.projet_amairi_mokhtar.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {

    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private Conseiller conseiller;
    
    @Builder.Default
    private List<Compte> comptes = new ArrayList<>();
    
    @Builder.Default
    private List<CarteBancaire> cartesBancaires = new ArrayList<>();
}
