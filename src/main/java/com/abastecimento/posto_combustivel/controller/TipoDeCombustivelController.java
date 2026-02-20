package com.abastecimento.posto_combustivel.controller;

import com.abastecimento.posto_combustivel.infrastructure.entities.TipoDeCombustivel;
import com.abastecimento.posto_combustivel.service.TipoDeCombustivelService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tipo-de-combustivel")
public class TipoDeCombustivelController {

    private TipoDeCombustivelService tipoDeCombustivelService;

    public TipoDeCombustivelController (TipoDeCombustivelService tipoDeCombustivelService){
        this.tipoDeCombustivelService = tipoDeCombustivelService;
    }

    @PostMapping
    public ResponseEntity<Void> criarTIpoDeCombustivel(@RequestBody TipoDeCombustivel tipoDeCombustivel){
        tipoDeCombustivelService.create(tipoDeCombustivel);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<TipoDeCombustivel>> findAll(){
        List<TipoDeCombustivel> tiposDeCombustivel = tipoDeCombustivelService.findAll();
        return ResponseEntity.ok().body(tiposDeCombustivel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoDeCombustivel> findById(@PathVariable Long id){
        TipoDeCombustivel tipoDeCombustivel = tipoDeCombustivelService.findById(id);
        return ResponseEntity.ok().body(tipoDeCombustivel);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoDeCombustivel> update(@PathVariable Long id, @RequestBody TipoDeCombustivel tipoDeCombustivel){
        TipoDeCombustivel atualizado = tipoDeCombustivelService.update(tipoDeCombustivel, id);
        return ResponseEntity.ok().body(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        tipoDeCombustivelService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
