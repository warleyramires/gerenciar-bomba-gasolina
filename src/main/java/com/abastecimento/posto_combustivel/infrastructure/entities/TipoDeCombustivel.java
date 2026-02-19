package com.abastecimento.posto_combustivel.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="tb_tipos_de_combustivel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoDeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_combustivel")
    private Long id;

    @Column(name = "nome_cobustivel", nullable = false)
    private String nome;

    @Column(name = "preco_por_litro", nullable = false)
    private BigDecimal precoPorLitro;


}
