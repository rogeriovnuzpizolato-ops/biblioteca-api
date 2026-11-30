package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.dto.EmprestimoCadastroDTO;
import com.example.bibliotecaapi.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {
    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService){
        this.emprestimoService = emprestimoService;
    }

    @PostMapping
    public ResponseEntity<Void> registrarEmprestimo (@RequestBody @Valid EmprestimoCadastroDTO dados){
        emprestimoService.registrarEmprestimo(dados);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
