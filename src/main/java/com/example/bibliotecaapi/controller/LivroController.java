package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*")
public class LivroController {

    @Autowired
    private LivroService livroService;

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

    // POST /livros -> cria um livro novo
    @PostMapping
    public Livro salvar(@RequestBody Livro livro) {
        return livroService.salvar(livro);
    }

    // DELETE /livros/1 -> remove um livro
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        livroService.deletar(id);
    }

    // PUT /livros/1/alugar
    @PutMapping("/{id}/alugar")
    public Livro alugar(@PathVariable Long id) {
        return livroService.alugar(id);
    }

    // PUT /livros/1/devolver
    @PutMapping("/{id}/devolver")
    public Livro devolver(@PathVariable Long id) {
        return livroService.devolver(id);
    }

}
