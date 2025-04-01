package com.example.api.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "questoes")
public class Questao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "enunciado", length = 255, nullable = false)
    private String enunciado;
    
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
}