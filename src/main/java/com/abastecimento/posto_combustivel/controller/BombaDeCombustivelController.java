package com.abastecimento.posto_combustivel.controller;


import com.abastecimento.posto_combustivel.infrastructure.entities.BombaDeCombustivel;
import com.abastecimento.posto_combustivel.service.BombaDeCombustivelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bombas-de-combustivel")
public class BombaDeCombustivelController {

    private final BombaDeCombustivelService bombaDeCombustivelService;

    public BombaDeCombustivelController(BombaDeCombustivelService bombaDeCombustivelService) {
        this.bombaDeCombustivelService = bombaDeCombustivelService;
    }

    @GetMapping
    public ResponseEntity<List<BombaDeCombustivel>> findAll() {
        return ResponseEntity.ok().body(bombaDeCombustivelService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombaDeCombustivel> findById(@PathVariable Long id) {
        return ResponseEntity.ok().body(bombaDeCombustivelService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BombaDeCombustivel> create(@RequestBody BombaDeCombustivel bombaDeCombustivel) {
        BombaDeCombustivel criada = bombaDeCombustivelService.create(bombaDeCombustivel);
        return ResponseEntity.status(201).body(criada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BombaDeCombustivel> update(@PathVariable Long id, @RequestBody BombaDeCombustivel bombaDeCombustivel) {
        BombaDeCombustivel atualizada = bombaDeCombustivelService.update(bombaDeCombustivel, id);
        return ResponseEntity.ok().body(atualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bombaDeCombustivelService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
