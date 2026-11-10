package com.example.bibliotecaapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class LivroCadastroDTO {

    @NotBlank(message = "O titulo é obrigatorio")
    private String titulo;

    @NotBlank(message = "O autor é obrigatorio")
    private String autor;

    @NotNull(message = "O ano de lançamento é obrigatorio")
    private Integer anoLancamento;

    @NotBlank(message = "O ISBN é obrigatorio")
    private String isbn;

    @NotNull(message = "A quantidade em estoque é obrigatoria")
    @Min(value = 0, message = "O estoque não pode ser negativo")
    private Integer quantidadeEstoque;

//    getters e setters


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

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}
