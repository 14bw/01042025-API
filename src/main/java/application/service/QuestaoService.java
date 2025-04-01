package com.example.api.service;

import com.example.api.model.Questao;
import com.example.api.repository.QuestaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestaoService {
    
    @Autowired
    private QuestaoRepository questaoRepository;
    
    public List<Questao> findAll() {
        return questaoRepository.findAll();
    }
    
    public Optional<Questao> findById(Long id) {
        return questaoRepository.findById(id);
    }
    
    public Questao save(Questao questao) {
        return questaoRepository.save(questao);
    }
    
    public void deleteById(Long id) {
        questaoRepository.deleteById(id);
    }
}