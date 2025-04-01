package com.example.api.controller;

import com.example.api.model.Opcao;
import com.example.api.service.OpcaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/opcoes")
public class OpcaoController {
    
    @Autowired
    private OpcaoService opcaoService;
    
    @GetMapping
    public ResponseEntity<List<Opcao>> getAllOpcoes() {
        List<Opcao> opcoes = opcaoService.findAll();
        return new ResponseEntity<>(opcoes, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Opcao> getOpcaoById(@PathVariable Long id) {
        Optional<Opcao> opcao = opcaoService.findById(id);
        return opcao.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<Opcao> createOpcao(@RequestBody Opcao opcao) {
        Opcao savedOpcao = opcaoService.save(opcao);
        return new ResponseEntity<>(savedOpcao, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Opcao> updateOpcao(@PathVariable Long id, @RequestBody Opcao opcao) {
        Optional<Opcao> opcaoOptional = opcaoService.findById(id);
        
        if (opcaoOptional.isPresent()) {
            opcao.setId(id);
            Opcao updatedOpcao = opcaoService.save(opcao);
            return new ResponseEntity<>(updatedOpcao, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteOpcao(@PathVariable Long id) {
        try {
            opcaoService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}