package com.abastecimento.posto_combustivel.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_abastecimento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Abastecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_abastecimento")
    private Long id;

    @ManyToOne
    @JoinColumn(name= "id_bomba", nullable = false)
    private BombaDeCombustivel bombaDeCombustivel;

    @Column(name = "data_abastecimento", nullable = false)
    private LocalDate dataAbastecimento;

    @Column(name = "quantidade_litros", nullable = false)
    private Double quantidadeLitros;

    @Column(name = "valor_total", nullable = false)
    private Double valorTotal;
}
