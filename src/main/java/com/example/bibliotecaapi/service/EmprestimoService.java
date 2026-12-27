package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.EmprestimoCadastroDTO;
import com.example.bibliotecaapi.dto.EmprestimoLivroRespostaDTO;
import com.example.bibliotecaapi.dto.EmprestimoRespostaDTO;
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
import java.util.*;

import static com.example.bibliotecaapi.model.StatusEntrega.DEVOLVIDO;
import static com.example.bibliotecaapi.model.StatusEntrega.PENDENTE;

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

            if (!livro.isAtivo()){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Esse livro se encontra desativado");
            }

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
            emprestimoLivro.setStatusEntrega(PENDENTE);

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

    @Transactional(readOnly = true)
    public StatusEmprestimo calcularStatusEmprestimo(Long emprestimoId){
        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Emprestimo não encontrado"
        ));
        List<EmprestimoLivro> exemplares = emprestimoLivroRepository.findByEmprestimoId(emprestimoId);

        return calcularStatus(emprestimo, exemplares);
    }

    @Transactional(readOnly = true)
    public List<EmprestimoRespostaDTO> listarEmprestimosPorUsuario (Long usuarioId){
        List<Emprestimo> emprestimos = emprestimoRepository.findByUsuarioId(usuarioId);

        if (emprestimos.isEmpty()){
            return new ArrayList<>();
        }

        List<Long> ids = new ArrayList<>();
        for(Emprestimo emprestimo : emprestimos){
            ids.add(emprestimo.getId());
        }

        List<EmprestimoLivro>todosExemplares =emprestimoLivroRepository.findByEmprestimoIdIn(ids);

        Map<Long, List<EmprestimoLivro>> exemplaresPorEmprestimo = new HashMap<>();
        for (EmprestimoLivro exemplar : todosExemplares ){
            exemplaresPorEmprestimo
                    .computeIfAbsent(exemplar.getEmprestimo().getId(), k -> new ArrayList<>())
                    .add(exemplar);
        }

        List<EmprestimoRespostaDTO> resposta = new ArrayList<>();
        for(Emprestimo emprestimo : emprestimos){
            List<EmprestimoLivro> exemplares = exemplaresPorEmprestimo.getOrDefault(emprestimo.getId(),new ArrayList<>());
            StatusEmprestimo status = calcularStatus(emprestimo, exemplares);

            List<EmprestimoLivroRespostaDTO> exemplaresDTO = new ArrayList<>();
            for (EmprestimoLivro exemplar : exemplares ){
                exemplaresDTO.add(new EmprestimoLivroRespostaDTO(
                        exemplar.getId(),
                        exemplar.getLivro().getId(),
                        exemplar.getLivro().getTitulo(),
                        exemplar.getStatusEntrega(),
                        exemplar.getDataDevolucaoEfetiva()
                ));
            }

            resposta.add(new EmprestimoRespostaDTO(
                    emprestimo.getId(), emprestimo.getDataEmprestimo(), emprestimo.getDataDevolucao(), status, exemplaresDTO
            ));
        }

        return resposta;
    }

    private StatusEmprestimo calcularStatus(
            Emprestimo emprestimo,
            List<EmprestimoLivro> exemplares
    ){
        if (exemplares.isEmpty()){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Emprestimo sem exemplares cadastrados"
            );
        }

        boolean possuiPendentes = false;
        boolean possuiAtraso = false;
        LocalDate hoje = LocalDate.now();
        LocalDate dataVencimento = emprestimo.getDataDevolucao();

        for (EmprestimoLivro exemplar : exemplares ){

            if (exemplar.getStatusEntrega() == null){
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                        "Exenplar sem Status definido"
                );
            }

            if (exemplar.getStatusEntrega() == PENDENTE && exemplar.getDataDevolucaoEfetiva() != null){
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                        "Exemplar pendente com data de devolucao efetiva preenchida"
                );
            }

            if (exemplar.getStatusEntrega() == DEVOLVIDO && exemplar.getDataDevolucaoEfetiva() == null){
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                        "Exemplar devolvido sem data de devolucao efetiva"
                );
            }

            if (exemplar.getStatusEntrega() == StatusEntrega.PENDENTE){
                possuiPendentes = true;
            }

            if (exemplar.getStatusEntrega() == DEVOLVIDO && exemplar.getDataDevolucaoEfetiva().isAfter(emprestimo.getDataDevolucao())){
                possuiAtraso = true;
            }
        }

        if (possuiPendentes){
            if ( hoje.isAfter(dataVencimento)){
                return StatusEmprestimo.EM_ATRASO;
            }else if (!hoje.isBefore(dataVencimento.minusDays(2))){
                return StatusEmprestimo.PROXIMO_DO_VENCIMENTO;
            }else {
                return StatusEmprestimo.EM_DIA;
            }
        }

        if (!possuiAtraso){
            return StatusEmprestimo.CONCLUIDO;
        }else{
            return StatusEmprestimo.CONCLUIDO_COM_ATRASO;
        }

    }
}
