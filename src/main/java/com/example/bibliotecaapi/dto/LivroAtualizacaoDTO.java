package com.example.bibliotecaapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LivroAtualizacaoDTO {
    @NotBlank(message = "O titulo é obrigatorio")
    private String titulo;

    @NotBlank(message = "O autor é obrigatorio")
    private String autor;

    @NotNull(message = "O ano de lancamento é obrigatorio")
    private Integer anoLancamento;

    @NotBlank(message = "O ISBN é obrigatorio")
    private String isbn;

    //getters e setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
