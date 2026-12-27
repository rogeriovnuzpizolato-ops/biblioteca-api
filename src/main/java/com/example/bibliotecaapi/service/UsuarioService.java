
package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.*;
import com.example.bibliotecaapi.exception.CredencialInvalidaException;
import com.example.bibliotecaapi.exception.RegraDeNegocioException;
import com.example.bibliotecaapi.model.Endereco;
import com.example.bibliotecaapi.model.Perfil;
import com.example.bibliotecaapi.model.Telefone;
import com.example.bibliotecaapi.model.Usuario;
import com.example.bibliotecaapi.repository.EnderecoRepository;
import com.example.bibliotecaapi.repository.TelefoneRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final EnderecoRepository enderecoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TelefoneRepository telefoneRepository;
    private final PasswordEncoder passwordEncoder;

    // Construtor
    public UsuarioService(
            UsuarioRepository usuarioRepository,
            EnderecoRepository enderecoRepository,
            TelefoneRepository telefoneRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
        this.telefoneRepository = telefoneRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Metodo privado para validar telefones
    private void validarTelefones(List<TelefoneDTO> telefones) {

        if (telefones == null || telefones.isEmpty()) {
            return;
        }

        // Verifica números repetidos na própria lista
        Set<String> numeros = telefones.stream()
                .map(TelefoneDTO::getNumero)
                .collect(Collectors.toSet());

        if (numeros.size() < telefones.size()) {
            throw new RegraDeNegocioException(
                    "A lista contém números de telefone repetidos."
            );
        }

        // Verifica números já cadastrados no banco
        for (String numero : numeros) {

            if (telefoneRepository.existsByNumero(numero)) {
                throw new RegraDeNegocioException(
                        "O telefone " + numero + " já está cadastrado."
                );
            }
        }
    }

    // Metodo para cadastrar usuário
    @Transactional
    public UsuarioRespostaDTO cadastrar(UsuarioCadastroDTO dados) {

        // Validar antes de criar o usuário ou salvar dados
        validarTelefones(dados.getTelefones());

        Usuario usuario = new Usuario();

        usuario.setCpf(dados.getCpf());
        usuario.setEmail(dados.getEmail());
        usuario.setNome(dados.getNome());

        String senhaHash = passwordEncoder.encode(dados.getSenha());
        usuario.setSenha(senhaHash);

        // Cadastrar endereço, caso tenha sido informado
        if (dados.getEndereco() != null) {

            Endereco endereco = new Endereco();

            endereco.setBairro(dados.getEndereco().getBairro());
            endereco.setCidade(dados.getEndereco().getCidade());
            endereco.setEstado(dados.getEndereco().getEstado());
            endereco.setCep(dados.getEndereco().getCep());
            endereco.setNumero(dados.getEndereco().getNumero());

            Endereco enderecoSalvo = enderecoRepository.save(endereco);

            usuario.setEndereco(enderecoSalvo);
        }

        // Associar telefones ao usuário
        if (dados.getTelefones() != null) {

            for (TelefoneDTO telefoneDTO : dados.getTelefones()) {

                Telefone telefone = new Telefone();

                telefone.setNumero(telefoneDTO.getNumero());
                telefone.setTipo(telefoneDTO.getTipo());

                usuario.adicionarTelefone(telefone);
            }
        }

        // Salvar usuário
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        // Montar resposta
        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

        resposta.setId(usuarioSalvo.getId());
        resposta.setCpf(usuarioSalvo.getCpf());
        resposta.setEmail(usuarioSalvo.getEmail());
        resposta.setNome(usuarioSalvo.getNome());

        return resposta;
    }

    // Metodo para autenticar usuário
    public UsuarioRespostaDTO autenticar(LoginDTO dados) {

        Usuario usuario = usuarioRepository
                .findByEmail(dados.getEmail())
                .orElseThrow(CredencialInvalidaException::new);

        boolean senhaCorreta = passwordEncoder.matches(
                dados.getSenha(),
                usuario.getSenha()
        );

        if (!senhaCorreta) {
            throw new CredencialInvalidaException();
        }

        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

        resposta.setId(usuario.getId());
        resposta.setCpf(usuario.getCpf());
        resposta.setEmail(usuario.getEmail());
        resposta.setNome(usuario.getNome());

        return resposta;
    }

    @Transactional
    public void definirPerfil(Long usuarioId, Perfil perfil, Long currentUsuarId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        Usuario currentUser = usuarioRepository.findById(currentUsuarId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        if (currentUser.getPerfil() != Perfil.ADMIN){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Acesso negado: Apenas ADMINISTRADORES podem alterar perfis");
        }
        usuario.setPerfil(perfil);
        usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioSelecaoDTO> listarParaSelecao (String nome, Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        if (usuario.getPerfil() != Perfil.ADMIN ){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Acesso negado: Apenas ADMINISTRADORES podem listar usuarios");
        }

        List<Usuario> usuarios;
        if (nome == null || nome.isBlank()){
            usuarios = usuarioRepository.findAllByOrderByNomeAsc();
        }else{
            usuarios = usuarioRepository.findByNomeContainingIgnoreCaseOrderByNomeAsc(nome.trim());
        }

        return usuarios.stream().map(UsuarioSelecaoDTO::new).collect(Collectors.toList());
    }
}
