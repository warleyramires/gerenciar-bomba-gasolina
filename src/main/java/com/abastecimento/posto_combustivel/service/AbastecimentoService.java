package com.abastecimento.posto_combustivel.service;

import com.abastecimento.posto_combustivel.infrastructure.entities.Abastecimento;
import com.abastecimento.posto_combustivel.infrastructure.entities.BombaDeCombustivel;
import com.abastecimento.posto_combustivel.infrastructure.repository.AbastecimentoRepository;
import com.abastecimento.posto_combustivel.infrastructure.repository.BombaDeCombustivelRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentoRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;
    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    public AbastecimentoService(AbastecimentoRepository abastecimentoRepository, BombaDeCombustivelService bombaDeCombustivelService, BombaDeCombustivelRepository bombaDeCombustivelRepository){
        this.abastecimentoRepository = abastecimentoRepository;
        this.bombaDeCombustivelService = bombaDeCombustivelService;
        this.bombaDeCombustivelRepository = bombaDeCombustivelRepository;
    }

    public void abastecer(Long idBomba, Double litros){
        BombaDeCombustivel bombaDeCombustivel = bombaDeCombustivelService.findById(idBomba);
        Double valorTotal = bombaDeCombustivel.getTipoDeCombustivel().getPrecoPorLitro()
                .multiply(BigDecimal.valueOf(litros))
                .doubleValue();

        Abastecimento abastecimento = Abastecimento.builder()
                .bombaDeCombustivel(bombaDeCombustivel)
                .dataAbastecimento(LocalDateTime.now().toLocalDate())
                .quantidadeLitros(litros)
                .valorTotal(valorTotal)
                .build();

        abastecimentoRepository.save(abastecimento);

    }

    public List<Abastecimento> findAll(){
        return abastecimentoRepository.findAll();
    }


}
