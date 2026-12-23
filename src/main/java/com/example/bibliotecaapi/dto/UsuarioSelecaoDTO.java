package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.Usuario;

public class UsuarioSelecaoDTO {

    private Long id;

    private String nome;

    private String email;

    //construtor parametrizado
    public UsuarioSelecaoDTO (Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

}
