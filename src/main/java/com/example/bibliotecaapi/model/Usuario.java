package com.example.bibliotecaapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String cpf;

    @Column(unique = true)
    private String email;

    private String nome;

    private String senha;

public Usuario(){

}

}
