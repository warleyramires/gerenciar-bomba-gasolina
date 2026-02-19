package com.abastecimento.posto_combustivel.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_bomba_de_combustivel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BombaDeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_bomba")
    private Long id;

    @Column(name = "nome_bomba", nullable = false)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "id_combustivel", nullable = false)
    private TipoDeCombustivel tipoDeCombustivel;
}
