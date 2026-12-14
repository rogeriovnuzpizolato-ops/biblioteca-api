package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.dto.EmprestimoCadastroDTO;
import com.example.bibliotecaapi.dto.EmprestimoLivroRespostaDTO;
import com.example.bibliotecaapi.dto.EmprestimoRespostaDTO;
import com.example.bibliotecaapi.model.StatusEmprestimo;
import com.example.bibliotecaapi.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PatchMapping("/itens/{emprestimoLivroId}/devolucao")
    public ResponseEntity<Void> registrarDevolucao (@PathVariable Long emprestimoLivroId){
        emprestimoService.registrarDevolucao(emprestimoLivroId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{emprestimoId}/status")
    public ResponseEntity<StatusEmprestimo> calcularStatusEmprestimo(@PathVariable Long emprestimoId){
        StatusEmprestimo statusEmprestimo = emprestimoService.calcularStatusEmprestimo(emprestimoId);
        return ResponseEntity.status(HttpStatus.OK).body(statusEmprestimo);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<EmprestimoRespostaDTO>> listarPorUsuario(@PathVariable Long usuarioId){
        List<EmprestimoRespostaDTO> lista = emprestimoService.listarEmprestimosPorUsuario(usuarioId);
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }
}
