package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.dto.LoginDTO;
import com.example.bibliotecaapi.dto.TelefoneDTO;
import com.example.bibliotecaapi.model.Endereco;
import com.example.bibliotecaapi.dto.UsuarioCadastroDTO;
import com.example.bibliotecaapi.dto.UsuarioRespostaDTO;
import com.example.bibliotecaapi.exception.CredencialInvalidaException;
import com.example.bibliotecaapi.model.Telefone;
import com.example.bibliotecaapi.model.Usuario;
import com.example.bibliotecaapi.repository.EnderecoRepository;
import com.example.bibliotecaapi.repository.TelefoneRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class UsuarioService {

    private final EnderecoRepository enderecoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TelefoneRepository telefoneRepository;

//    construtor
    public UsuarioService(
            UsuarioRepository usuarioRepository,
            EnderecoRepository enderecoRepository,
            TelefoneRepository telefoneRepository,
            PasswordEncoder passwordEncoder ) {
        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
        this.telefoneRepository = telefoneRepository;
        this.passwordEncoder = passwordEncoder;
    }

//    metodo cadastrar usuario
    public UsuarioRespostaDTO cadastrar(UsuarioCadastroDTO dados){

        Usuario usuario = new Usuario();

        usuario.setCpf(dados.getCpf());
        usuario.setEmail(dados.getEmail());
        usuario.setNome(dados.getNome());

        String senhaHash = passwordEncoder.encode(dados.getSenha());
        usuario.setSenha(senhaHash);

        if (dados.getEndereco() != null){

            Endereco endereco = new Endereco();

            endereco.setBairro(dados.getEndereco().getBairro());
            endereco.setCidade(dados.getEndereco().getCidade());
            endereco.setEstado(dados.getEndereco().getEstado());
            endereco.setCep(dados.getEndereco().getCep());
            endereco.setNumero(dados.getEndereco().getNumero());

            Endereco enderecoSalvo = enderecoRepository.save(endereco);

            usuario.setEndereco(enderecoSalvo);
        }

        if(dados.getTelefones() != null){
            for(TelefoneDTO telefoneDTO : dados.getTelefones()){
                Telefone telefone = new Telefone();

                telefone.setNumero(telefoneDTO.getNumero());
                telefone.setTipo(telefoneDTO.getTipo());

                usuario.adicionarTelefone(telefone);
            }
        }

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

        resposta.setId(usuarioSalvo.getId());
        resposta.setCpf(usuarioSalvo.getCpf());
        resposta.setEmail(usuarioSalvo.getEmail());
        resposta.setNome(usuarioSalvo.getNome());

        return resposta;
    }

//    metodo autenticarUsuario
   public UsuarioRespostaDTO autenticar(LoginDTO dados){
       Usuario usuario = usuarioRepository
               .findByEmail(dados.getEmail())
               .orElseThrow(() ->
                       new CredencialInvalidaException());

       boolean senhaCorreta = passwordEncoder.matches(
               dados.getSenha(),
               usuario.getSenha()
       );

       if (!senhaCorreta){
           throw new CredencialInvalidaException();
       }

       UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();
       resposta.setId(usuario.getId());
       resposta.setCpf(usuario.getCpf());
       resposta.setEmail(usuario.getEmail());
       resposta.setNome(usuario.getNome());

       return resposta;

   }

}
