package com.example.api.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "opcoes")
public class Opcao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "descricao", length = 255, nullable = false)
    private String descricao;
    
    @Column(name = "correta", nullable = false)
    private Boolean correta;
    
    @ManyToOne
    @JoinColumn(name = "questao_id", nullable = false)
    private Questao questao;
}