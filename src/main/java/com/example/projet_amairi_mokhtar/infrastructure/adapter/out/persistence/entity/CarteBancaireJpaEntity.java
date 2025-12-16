package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity;

import com.example.projet_amairi_mokhtar.domain.model.TypeCarte;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "carte_bancaire")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarteBancaireJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeCarte type;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientJpaEntity client;
}
