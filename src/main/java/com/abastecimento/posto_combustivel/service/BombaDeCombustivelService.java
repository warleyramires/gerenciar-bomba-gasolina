package com.abastecimento.posto_combustivel.service;

import com.abastecimento.posto_combustivel.infrastructure.entities.BombaDeCombustivel;
import com.abastecimento.posto_combustivel.infrastructure.repository.BombaDeCombustivelRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BombaDeCombustivelService {

    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    public BombaDeCombustivelService(BombaDeCombustivelRepository bombaDeCombustivelRepository){
        this.bombaDeCombustivelRepository = bombaDeCombustivelRepository;
    }

    public BombaDeCombustivel create(BombaDeCombustivel bombaDeCombustivel){
        if(bombaDeCombustivel.getNome() == null || bombaDeCombustivel.getNome().isBlank()){
            throw new IllegalArgumentException("O nome da bomba de combustivel não pode ser vazio");
        }else if(bombaDeCombustivel.getTipoDeCombustivel() == null || bombaDeCombustivel.getTipoDeCombustivel().getId() == null){
            throw new IllegalArgumentException("O tipo de combustivel da bomba de combustivel não pode ser vazio.");
        }

        return bombaDeCombustivelRepository.save(bombaDeCombustivel);
    }

    public BombaDeCombustivel findById(Long id){
        if(id == null){
            throw new IllegalArgumentException("O id da bomba de combustivel não pode ser vazio.");
        }

       return bombaDeCombustivelRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Bomba de combustivel não encontrada"));

    }

    public List<BombaDeCombustivel> findAll(){
        return bombaDeCombustivelRepository.findAll();
    }

    @Transactional
    public void deleteById(Long id){
        if(id == null){
            throw new IllegalArgumentException("O id da bomba de combustivel não pode ser vazio.");
        }
        bombaDeCombustivelRepository.deleteById(id);
    }

    public BombaDeCombustivel update(BombaDeCombustivel bombaDeCombustivel, Long id){
        if(id == null){
            throw new IllegalArgumentException("O id da bomba de combustivel não pode ser vazio.");
        }
        Optional<BombaDeCombustivel> bombaDeCombustivel1 = bombaDeCombustivelRepository.findById(id);

        if(bombaDeCombustivel1.isPresent()){
            BombaDeCombustivel bombaDeCombustivel2 = bombaDeCombustivel1.get();
            bombaDeCombustivel2.setNome(bombaDeCombustivel.getNome());
            bombaDeCombustivel2.setTipoDeCombustivel(bombaDeCombustivel.getTipoDeCombustivel());
            return bombaDeCombustivelRepository.save(bombaDeCombustivel2);
        }

        return null;
    }
}
