package com.example.bibliotecaapi.dto;

import com.example.bibliotecaapi.model.StatusEmprestimo;

import java.time.LocalDate;
import java.util.List;

public class EmprestimoRespostaDTO {
    private final Long id;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataDevolucao;
    private final StatusEmprestimo status;
    private final boolean alertaVencimento;
    private final List<EmprestimoLivroRespostaDTO> exemplares;

    public EmprestimoRespostaDTO(
            Long id, LocalDate dataEmprestimo, LocalDate dataDevolucao, StatusEmprestimo status,
            boolean alertaVencimento, List<EmprestimoLivroRespostaDTO> exemplares
    ){
        this.id = id;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.status = status;
        this.alertaVencimento = alertaVencimento;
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

    public boolean isAlertaVencimento() {
        return alertaVencimento;
    }

    public List<EmprestimoLivroRespostaDTO> getExemplares() {
        return exemplares;
    }
}
