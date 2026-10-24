package com.example.bibliotecaapi.dto;

import jakarta.validation.constraints.NotBlank;

public class TelefoneDTO {
    @NotBlank
    private String numero;
    private String tipo;

    public TelefoneDTO(){

    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
