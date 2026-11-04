package com.example.bibliotecaapi.service;


import com.example.bibliotecaapi.dto.TelefoneRespostaDTO;
import com.example.bibliotecaapi.model.Telefone;
import com.example.bibliotecaapi.repository.TelefoneRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.example.bibliotecaapi.dto.TelefoneDTO;

import java.util.List;

@Service
public class TelefoneService {
    private final UsuarioRepository usuarioRepository;
    private final TelefoneRepository telefoneRepository;

    public TelefoneService(UsuarioRepository usuarioRepository, TelefoneRepository telefoneRepository){
        this.usuarioRepository = usuarioRepository;
        this.telefoneRepository = telefoneRepository;
    }

    @Transactional
    public void excluir(Long usuarioId, Long telefoneId) {
      var usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
              HttpStatus.NOT_FOUND,
              "Usuario não encontrado"
      ));

      var telefone = usuario.getTelefones()
              .stream()
              .filter(t -> t.getId().equals(telefoneId))
              .findFirst()
              .orElseThrow(() -> new ResponseStatusException(
                      HttpStatus.NOT_FOUND,
                      "Telefone não encontrado para este usuario"
      ));

      if(usuario.getTelefones().size() <=1){
          throw new ResponseStatusException(
                  HttpStatus.CONFLICT,
                  "O usuario deve possuir ao menos um telefone"
          );
      }

      usuario.removerTelefone(telefone);
    }

    @Transactional
    public void adicionar(Long usuarioId, TelefoneDTO dados){
        var usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "usuario não encontrado"
        ));

        if(telefoneRepository.existsByNumero(dados.getNumero())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Telefone já cadastrado"
            );
        }

        Telefone telefone = new Telefone();
        telefone.setNumero(dados.getNumero());
        telefone.setTipo(dados.getTipo());

        usuario.adicionarTelefone(telefone);

        usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<TelefoneRespostaDTO> listarPorUsuario(Long usuarioId){
        var usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        return usuario.getTelefones()
                .stream()
                .map(TelefoneRespostaDTO::new)
                .toList();
    }

    @Transactional
    public void atualizar(Long usuarioId, Long telefoneId, TelefoneDTO dados){
        var usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        var telefone = usuario.getTelefones()
                .stream()
                .filter(t -> t.getId().equals(telefoneId))
                .findFirst()
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Telefone não encontrado para esse usuario"
                ));

        if(!dados.getNumero().equals(telefone.getNumero()) && telefoneRepository.existsByNumero(dados.getNumero())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Telefone já cadastrado"
            );
        }

        telefone.setNumero(dados.getNumero());
        telefone.setTipo(dados.getTipo());
    }

}
