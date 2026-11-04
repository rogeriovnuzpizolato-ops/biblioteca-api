package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.TipoTelefone;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class TelefoneDTO {
    @NotBlank
    @Pattern( regexp = "^\\d{10,11}$",message = "O telefone deve conter DDD e 10 ou 11 dígitos")
    private String numero;
    @NotNull
    private TipoTelefone tipo;

    public TelefoneDTO(){

    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public TipoTelefone getTipo() {
        return tipo;
    }

    public void setTipo(TipoTelefone tipo) {
        this.tipo = tipo;
    }
}
