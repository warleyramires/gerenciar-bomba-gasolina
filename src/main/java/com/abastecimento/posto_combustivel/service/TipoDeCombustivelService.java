package com.abastecimento.posto_combustivel.service;

import com.abastecimento.posto_combustivel.infrastructure.entities.BombaDeCombustivel;
import com.abastecimento.posto_combustivel.infrastructure.entities.TipoDeCombustivel;
import com.abastecimento.posto_combustivel.infrastructure.repository.TipoDeCombustivelRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TipoDeCombustivelService {

    private final TipoDeCombustivelRepository tipoDeCombustivelRepository;

    public TipoDeCombustivelService(TipoDeCombustivelRepository tipoDeCombustivelRepository){
        this.tipoDeCombustivelRepository = tipoDeCombustivelRepository;
    }

    public TipoDeCombustivel create(TipoDeCombustivel tipoDeCombustivel){
        if(tipoDeCombustivel.getNome() == null || tipoDeCombustivel.getNome().isBlank()){
            throw new IllegalArgumentException("O nome do tipo de combustivel não pode ser vazio.");
        }else if(tipoDeCombustivel.getPrecoPorLitro() == null || tipoDeCombustivel.getPrecoPorLitro().compareTo(BigDecimal.ZERO)< 0){
             throw new IllegalArgumentException("O preço por litro do combustivel deve ser maior que zero.");
        }

        return tipoDeCombustivelRepository.save(tipoDeCombustivel);
    }

    public TipoDeCombustivel findById(Long id){
        if(id == null){
            throw new IllegalArgumentException("O id do tipo de combustivel não pode ser vazio.");
        }

        return tipoDeCombustivelRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Tipo de combustivel não encontrado"));
    }

    public List<TipoDeCombustivel> findAll(){
        return tipoDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deleteById(Long id){
        if(id == null){
            throw new IllegalArgumentException("O id do tipo de combustivel não pode ser vazio.");
        }
        tipoDeCombustivelRepository.deleteById(id);
    }

    public TipoDeCombustivel update(TipoDeCombustivel tipoDeCombustivel, Long id){
        if(id == null){
            throw new IllegalArgumentException("O ida do tipo de combustivel não pode ser vazio.");
        }
        Optional<TipoDeCombustivel> combustivelExiste = tipoDeCombustivelRepository.findById(id);

        if(combustivelExiste.isPresent()){
            TipoDeCombustivel tipoDeCombustivelAtualizado = combustivelExiste.get();
            tipoDeCombustivelAtualizado.setNome(tipoDeCombustivel.getNome());
            tipoDeCombustivelAtualizado.setPrecoPorLitro(tipoDeCombustivel.getPrecoPorLitro());
            return tipoDeCombustivelRepository.save(tipoDeCombustivelAtualizado);
        }

        return null;
    }
}
