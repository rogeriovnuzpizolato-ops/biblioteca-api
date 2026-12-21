package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.LivroCadastroDTO;
import com.example.bibliotecaapi.model.Livro;
import com.example.bibliotecaapi.model.Perfil;
import com.example.bibliotecaapi.model.StatusEntrega;
import com.example.bibliotecaapi.model.Usuario;
import com.example.bibliotecaapi.repository.EmprestimoLivroRepository;
import com.example.bibliotecaapi.repository.LivroRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.bibliotecaapi.exception.LivroNaoEncontradoException;
import com.example.bibliotecaapi.exception.RegraDeNegocioException;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final EmprestimoLivroRepository emprestimoLivroRepository;

    public LivroService(
            LivroRepository livroRepository,
            UsuarioRepository usuarioRepository,
            EmprestimoLivroRepository emprestimoLivroRepository
    ){
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoLivroRepository = emprestimoLivroRepository;
    }


    // Listar todos os livros
    public List<Livro> listarTodos() {
        return livroRepository.findByAtivoTrue();
    }

    // Buscar um livro por ID
    public Livro buscarPorId(Long id) {
        return livroRepository.findByIdAndAtivoTrue(id).orElseThrow(()-> new LivroNaoEncontradoException(
                "Livro não encontrado com o ID: " +  id
        ));
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Livro atualizar(Long id, LivroCadastroDTO dados, Long usuarioId){

        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario nao encontrado"
        ));

        if (usuario.getPerfil() != Perfil.ADMIN){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Acesso negado: Apenas ADMINISTRADORES podem atualizar livros");
        }

        Livro livro = livroRepository.buscarPorIdComBloqueio(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Livro não encontrado"
        ));

        if (!livro.isAtivo()){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Esse livro se encontra desativado");
        }

        if(!livro.getIsbn().equals(dados.getIsbn()) && livroRepository.existsByIsbn(dados.getIsbn())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ISBN já cadastrado");
        }
        livro.setAutor(dados.getAutor());
        livro.setTitulo(dados.getTitulo());
        livro.setAnoLancamento(dados.getAnoLancamento());
        livro.setIsbn(dados.getIsbn());
        livro.setQuantidadeEstoque(dados.getQuantidadeEstoque());

        return livro;

    }

    // Salvar (criar ou atualizar) um livro
    public Livro salvar(Livro livro) {
        return livroRepository.save(livro);
    }

    // Deletar um livro
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void deletar(Long id, Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario nao encontrado"
        ));

        if (usuario.getPerfil() != Perfil.ADMIN){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Acesso negado: Apenas ADMINISTRADORES podem excluir livros");
        }

        Livro livro = livroRepository.buscarPorIdComBloqueio(id).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Livro nao encontrado"
        ));

        if (emprestimoLivroRepository.existsByLivroIdAndStatusEntrega(livro.getId(), StatusEntrega.PENDENTE)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Não é possivel excluir o livro, existem exemplares pendendentes");
        }

        livro.setAtivo(false);
    }

    public Livro cadastrar(LivroCadastroDTO dados, Long usuarioId){
        //buscar usuario que esta tentando cadastrar livro
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        //validar se é admnistrador
        if (usuario.getPerfil() != Perfil.ADMIN){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Acesso negado: Apenas ADMINSTRADORES podem cadastrar livros");
        }

        //valida o ISBN
        if(livroRepository.existsByIsbn(dados.getIsbn())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "ISBN já cadastrado"
            );
        }

        //cadastra o livro
        Livro livro = new Livro();

        livro.setAutor(dados.getAutor());

        livro.setTitulo(dados.getTitulo());

        livro.setAnoLancamento(dados.getAnoLancamento());

        livro.setIsbn(dados.getIsbn());

        livro.setQuantidadeEstoque(dados.getQuantidadeEstoque());

        return livroRepository.save(livro);
    }

}
