package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    //alugar livro
    public Livro alugar(Long id) {
        Livro livro = livroRepository.findById(id).orElse(null);

        if(livro == null){
            throw new RuntimeException("Livro não Encontrado");
        }

        if(!livro.getDisponivel()){
            throw new RuntimeException("Livro já está emprestado");
        }

        livro.setDisponivel(false);
        return livroRepository.save(livro);
    }

    //devolver Livro
    public Livro devolver(Long id){
        Livro livro = livroRepository.findById(id).orElse(null);

        if(livro == null){
            throw new RuntimeException("Livro não encontrado");
        }

        if(livro.getDisponivel()){
            throw new RuntimeException("Livro disponivel, não estava emprestado");
        }
        livro.setDisponivel(true);
        return livroRepository.save(livro);
    }
}
