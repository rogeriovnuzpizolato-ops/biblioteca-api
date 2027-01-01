package com.example.bibliotecaapi.security;

import com.example.bibliotecaapi.model.Usuario;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioAutenticadoService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioAutenticadoService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public Long obterId(UserDetails userDetails){
        if(userDetails == null){
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "UserDetails não pode ser nulo"
            );
        }

        return usuarioRepository.findByEmail(userDetails.getUsername())
                .map(Usuario::getId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,"Usuario não encontrado"
                ));
    }
}
