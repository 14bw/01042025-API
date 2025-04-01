package com.example.api.controller;

import com.example.api.model.Questao;
import com.example.api.service.QuestaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/questoes")
public class QuestaoController {
    
    @Autowired
    private QuestaoService questaoService;
    
    @GetMapping
    public ResponseEntity<List<Questao>> getAllQuestoes() {
        List<Questao> questoes = questaoService.findAll();
        return new ResponseEntity<>(questoes, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Questao> getQuestaoById(@PathVariable Long id) {
        Optional<Questao> questao = questaoService.findById(id);
        return questao.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<Questao> createQuestao(@RequestBody Questao questao) {
        Questao savedQuestao = questaoService.save(questao);
        return new ResponseEntity<>(savedQuestao, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Questao> updateQuestao(@PathVariable Long id, @RequestBody Questao questao) {
        Optional<Questao> questaoOptional = questaoService.findById(id);
        
        if (questaoOptional.isPresent()) {
            questao.setId(id);
            Questao updatedQuestao = questaoService.save(questao);
            return new ResponseEntity<>(updatedQuestao, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteQuestao(@PathVariable Long id) {
        try {
            questaoService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}