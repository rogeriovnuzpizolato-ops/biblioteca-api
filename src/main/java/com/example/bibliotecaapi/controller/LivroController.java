package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.dto.LivroAtualizacaoDTO;
import com.example.bibliotecaapi.dto.LivroCadastroDTO;
import com.example.bibliotecaapi.dto.LivroEstoqueDTO;
import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.service.LivroService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @PostMapping
    public ResponseEntity<Livro> cadastrar(@RequestBody @Valid LivroCadastroDTO dados, @RequestHeader("X-User-Id") Long usuarioId){
        Livro livro = livroService.cadastrar(dados, usuarioId);
        return ResponseEntity.status(HttpStatus.CREATED).body(livro);
    }

    // GET /livros -> lista todos
    @GetMapping
    public List<Livro> listarTodos() {
        return livroService.listarTodos();
    }

    // GET /livros/1 -> busca um livro pelo id
    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable Long id) {
        return livroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid LivroAtualizacaoDTO dados,
            @RequestHeader("X-User-Id") Long usuarioId
    ){
        Livro livro = livroService.atualizar(id, dados, usuarioId);
        return ResponseEntity.status(HttpStatus.OK).body(livro);
    }

    // DELETE /livros/1 -> remove um livro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long usuarioId
    ) {
        livroService.deletar(id, usuarioId);
        return  ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estoque")
    public ResponseEntity<Livro> movimentarEstoque (
            @PathVariable Long id,
            @RequestBody @Valid LivroEstoqueDTO dados,
            @RequestHeader("X-User-Id") Long usuarioId
    ){
        Livro livro = livroService.movimentarEstoque(id, dados, usuarioId);
        return ResponseEntity.ok(livro);
    }

}
