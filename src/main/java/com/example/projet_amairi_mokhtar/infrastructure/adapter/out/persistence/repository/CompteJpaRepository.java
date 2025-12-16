package com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.repository;

import com.example.projet_amairi_mokhtar.infrastructure.adapter.out.persistence.entity.CompteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteJpaRepository extends JpaRepository<CompteJpaEntity, Long> {
}
