package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.EmprestimoCadastroDTO;
import com.example.bibliotecaapi.model.*;
import com.example.bibliotecaapi.repository.EmprestimoLivroRepository;
import com.example.bibliotecaapi.repository.EmprestimoRepository;
import com.example.bibliotecaapi.repository.LivroRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import jakarta.persistence.LockModeType;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.server.ResponseStatusException;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;

import static com.example.bibliotecaapi.model.StatusEntrega.DEVOLVIDO;

@Service
public class EmprestimoService {
    private final EmprestimoLivroRepository emprestimoLivroRepository;
    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;
    private final EntityManager entityManager;
    public EmprestimoService(
            EmprestimoRepository emprestimoRepository,
            UsuarioRepository usuarioRepository,
            LivroRepository livroRepository,
            EmprestimoLivroRepository emprestimoLivroRepository,
            EntityManager entityManager){
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
        this.emprestimoLivroRepository = emprestimoLivroRepository;
        this.entityManager = entityManager;
    }

    public Usuario buscarUsuario(Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        return usuario;
    }

    @Transactional
    public void registrarEmprestimo(EmprestimoCadastroDTO dados){
        Usuario usuario = buscarUsuario(dados.getUsuarioId());
        Map<Long, Integer> quantidades = new TreeMap<>();

        for(Long livroId : dados.getLivrosIds()){
            int quantidadeAtual = quantidades.getOrDefault(livroId,0);
            quantidades.put(livroId, quantidadeAtual +1);
        }

        for(Map.Entry<Long, Integer> entrada : quantidades.entrySet()){
            Long livroId = entrada.getKey();
            int quantidadeSolicitada = entrada.getValue();

            Livro livro = livroRepository.buscarPorIdComBloqueio(livroId).orElseThrow(()-> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Livro não encontrado"
            ));

            if(livro.getQuantidadeEstoque() < quantidadeSolicitada){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Livro sem estoque disponivel");
            }

            livro.setQuantidadeEstoque(livro.getQuantidadeEstoque()-quantidadeSolicitada);

        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setUsuario(usuario);

        LocalDate hoje = LocalDate.now();
        LocalDate prazoDevolucao = hoje.plusDays(5);
        emprestimo.setDataEmprestimo(hoje);
        emprestimo.setDataDevolucao(prazoDevolucao);


        Emprestimo emprestimoSalvo = emprestimoRepository.save(emprestimo);

        for(Long livroId : dados.getLivrosIds()){
            Livro livro = livroRepository.findById(livroId).orElseThrow(()-> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Livro não encontrado"
            ));

            EmprestimoLivro emprestimoLivro = new EmprestimoLivro();

            emprestimoLivro.setEmprestimo(emprestimoSalvo);
            emprestimoLivro.setLivro(livro);
            emprestimoLivro.setStatusEntrega(StatusEntrega.PENDENTE);

            emprestimoLivroRepository.save(emprestimoLivro);
        }
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void registrarDevolucao(Long emprestimoLivroId){
        EmprestimoLivro emprestimoLivro = emprestimoLivroRepository.buscarPorIdComBloqueio(emprestimoLivroId).orElseThrow(
                () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Item de emprestimo não encontrado"
        ));

        if (emprestimoLivro.getStatusEntrega() == DEVOLVIDO){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Item de emprestimo já devolvido");
        }

        Long livroId = emprestimoLivro.getLivro().getId();

        Livro livro = livroRepository.buscarPorIdComBloqueio(livroId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Livro não encontrado"
        ));

        entityManager.refresh(livro, LockModeType.PESSIMISTIC_WRITE);

        emprestimoLivro.setStatusEntrega(DEVOLVIDO);
        emprestimoLivro.setDataDevolucaoEfetiva(LocalDate.now());
        livro.setQuantidadeEstoque(livro.getQuantidadeEstoque() + 1);
    }
}
