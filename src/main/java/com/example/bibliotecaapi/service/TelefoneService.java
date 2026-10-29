package com.example.bibliotecaapi.service;


import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TelefoneService {
    private final UsuarioRepository usuarioRepository;

    public TelefoneService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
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
}
