package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.TipoMovimentacaoEstoque;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LivroEstoqueDTO {
    @NotNull
    private TipoMovimentacaoEstoque tipo;

    @NotNull
    @Positive
    private Integer quantidade;

    //getters e setters


    public TipoMovimentacaoEstoque getTipo() {
        return tipo;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setTipo(TipoMovimentacaoEstoque tipo) {
        this.tipo = tipo;
    }
}
