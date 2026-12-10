package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.StatusEmprestimo;

import java.time.LocalDate;
import java.util.List;

public class EmprestimoRespostaDTO {
    private final Long id;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataDevolucao;
    private final StatusEmprestimo status;
    private final List<EmprestimoLivroRespostaDTO> exemplares;

    public EmprestimoRespostaDTO(
            Long id, LocalDate dataEmprestimo, LocalDate dataDevolucao, StatusEmprestimo status,
            List<EmprestimoLivroRespostaDTO> exemplares
    ){
        this.id = id;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
        this.exemplares = exemplares;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public StatusEmprestimo getStatus() {
        return status;
    }

    public List<EmprestimoLivroRespostaDTO> getExemplares() {
        return exemplares;
    }
}
