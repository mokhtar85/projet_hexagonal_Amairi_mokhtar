package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conseiller")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConseillerJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @OneToMany(mappedBy = "conseiller")
    private List<ClientJpaEntity> clients = new ArrayList<>();
}
