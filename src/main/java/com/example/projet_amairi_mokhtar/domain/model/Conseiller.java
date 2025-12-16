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
public class Conseiller {

    private Long id;
    private String nom;
    private String prenom;
    
    @Builder.Default
    private List<Client> clients = new ArrayList<>();
}
