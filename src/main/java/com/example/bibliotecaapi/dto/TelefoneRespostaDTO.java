package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.Telefone;
import com.example.bibliotecaapi.model.TipoTelefone;

public class TelefoneRespostaDTO {
    private Long id;
    private String numero;
    private TipoTelefone tipo;

    public TelefoneRespostaDTO(Telefone telefone){
        this.id = telefone.getId();
        this.numero = telefone.getNumero();
        this.tipo = telefone.getTipo();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Long getId() {
        return id;
    }

    public TipoTelefone getTipo() {
        return tipo;
    }

    public void setTipo(TipoTelefone tipo) {
        this.tipo = tipo;
    }
}
