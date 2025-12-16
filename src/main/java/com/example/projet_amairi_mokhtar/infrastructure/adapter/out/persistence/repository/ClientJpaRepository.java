package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository;

import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.ClientJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientJpaEntity, Long> {
}
