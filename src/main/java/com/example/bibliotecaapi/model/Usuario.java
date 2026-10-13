package com.example.bibliotecaapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")

public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String cpf;

    private String email;

    private String nome;

    private String senha;

public Usuario(){

}

}
