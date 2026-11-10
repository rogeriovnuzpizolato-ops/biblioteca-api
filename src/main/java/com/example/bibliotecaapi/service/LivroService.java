package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.LivroCadastroDTO;
import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.bibliotecaapi.exception.LivroNaoEncontradoException;
import com.example.bibliotecaapi.exception.RegraDeNegocioException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }


    // Listar todos os livros
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    // Buscar um livro por ID
    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id).orElseThrow(()-> new LivroNaoEncontradoException(
                "Livro não encontrado com o ID: " +  id
        ));
    }

    public Livro atualizar(Long id, LivroCadastroDTO dados){

        Livro livro = buscarPorId(id);

        if(!livro.getIsbn().equals(dados.getIsbn()) && livroRepository.existsByIsbn(dados.getIsbn())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ISBN já cadastrado");
        }
        livro.setAutor(dados.getAutor());
        livro.setTitulo(dados.getTitulo());
        livro.setAnoLancamento(dados.getAnoLancamento());
        livro.setIsbn(dados.getIsbn());
        livro.setQuantidadeEstoque(dados.getQuantidadeEstoque());

        return livroRepository.save(livro);

    }

    // Salvar (criar ou atualizar) um livro
    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    // Deletar um livro
    public void deletar(Long id) {
        buscarPorId(id);
        livroRepository.deleteById(id);
    }

    public Livro cadastrar(LivroCadastroDTO dados){
        if(livroRepository.existsByIsbn(dados.getIsbn())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "ISBN já cadastrado"
            );
        }

        Livro livro = new Livro();

        livro.setAutor(dados.getAutor());

        livro.setTitulo(dados.getTitulo());

        livro.setAnoLancamento(dados.getAnoLancamento());

        livro.setIsbn(dados.getIsbn());

        livro.setQuantidadeEstoque(dados.getQuantidadeEstoque());

        return livroRepository.save(livro);
    }

}
