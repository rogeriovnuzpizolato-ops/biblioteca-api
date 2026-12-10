package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.StatusEntrega;

import java.time.LocalDate;

public class EmprestimoLivroRespostaDTO {
    private final Long id;
    private final Long livroId;
    private final String titulo;
    private final StatusEntrega statusEntrega;
    private final LocalDate dataDevolucaoEfetiva;

    public EmprestimoLivroRespostaDTO(
            Long id, Long livroId, String titulo, StatusEntrega statusEntrega, LocalDate dataDevolucaoEfetiva
    ){
        this.id = id;
        this.livroId = livroId;
        this.titulo = titulo;
        this.statusEntrega = statusEntrega;
        this.dataDevolucaoEfetiva = dataDevolucaoEfetiva;
    }

    public Long getId() {
        return id;
    }

    public Long getLivroId() {
        return livroId;
    }


    public String getTitulo() {
        return titulo;
    }


    public StatusEntrega getStatusEntrega() {
        return statusEntrega;
    }


    public LocalDate getDataDevolucaoEfetiva() {
        return dataDevolucaoEfetiva;
    }

}
