package com.abastecimento.posto_combustivel.controller;

import com.abastecimento.posto_combustivel.infrastructure.entities.Abastecimento;
import com.abastecimento.posto_combustivel.service.AbastecimentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/abastecimento")
public class AbastecimentoController {

    private final AbastecimentoService abastacimentoService;

    public AbastecimentoController(AbastecimentoService abastacimentoService){
        this.abastacimentoService = abastacimentoService;
    }

    @PostMapping
    public ResponseEntity<Void> abastecer(@RequestParam("idBomba") Long idBomba, @RequestParam("quantidadeEmLitros") Double quantidade){
        abastacimentoService.abastecer(idBomba, quantidade);
        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> findAll(){
        List<Abastecimento> abastecimentos = abastacimentoService.findAll();

        return  ResponseEntity.ok().body(abastecimentos);
    }


}
