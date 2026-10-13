package com.example.bibliotecaapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "endereco")

public class Endereco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bairro;

    @Column(nullable = false)
    private String cidade;

    private String estado;

    @Column(nullable = false)
    private Integer cep;

    private Integer numero;

//    construtor vazio
    public Endereco(){

    }
}
