package com.abastecimento.posto_combustivel.infrastructure.repository;

import com.abastecimento.posto_combustivel.infrastructure.entities.TipoDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoDeCombustivelRepository extends JpaRepository<TipoDeCombustivel, Long> {
}
