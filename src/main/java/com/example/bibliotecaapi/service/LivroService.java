package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.bibliotecaapi.exception.LivroNaoEncontradoException;
import com.example.bibliotecaapi.exception.RegraDeNegocioException;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    // Listar todos os livros
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    // Buscar um livro por ID
    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id).orElse(null);
    }

    // Salvar (criar ou atualizar) um livro
    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    // Deletar um livro
    public void deletar(Long id) {
        livroRepository.deleteById(id);
    }

}
