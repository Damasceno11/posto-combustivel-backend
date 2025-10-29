package com.pedrodamasceno.posto_combustivel.infrastructure.repositories;

import com.pedrodamasceno.posto_combustivel.infrastructure.entities.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer> {
}
