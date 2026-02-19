package com.abastecimento.posto_combustivel.infrastructure.repository;

import com.abastecimento.posto_combustivel.infrastructure.entities.BombaDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BombaDeCombustivelRepository extends JpaRepository<BombaDeCombustivel, Long> {
}
