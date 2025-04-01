package com.example.api.service;

import com.example.api.model.Opcao;
import com.example.api.repository.OpcaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OpcaoService {
    
    @Autowired
    private OpcaoRepository opcaoRepository;
    
    public List<Opcao> findAll() {
        return opcaoRepository.findAll();
    }
    
    public Optional<Opcao> findById(Long id) {
        return opcaoRepository.findById(id);
    }
    
    public Opcao save(Opcao opcao) {
        return opcaoRepository.save(opcao);
    }
    
    public void deleteById(Long id) {
        opcaoRepository.deleteById(id);
    }
}