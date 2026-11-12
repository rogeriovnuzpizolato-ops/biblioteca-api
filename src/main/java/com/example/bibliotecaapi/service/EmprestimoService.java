package com.example.bibliotecaapi.service;

import com.example.bibliotecaapi.model.Usuario;
import com.example.bibliotecaapi.repository.EmprestimoRepository;
import com.example.bibliotecaapi.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmprestimoService {
    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioRepository usuarioRepository;
    public EmprestimoService(EmprestimoRepository emprestimoRepository, UsuarioRepository usuarioRepository){
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario buscarUsuario(Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Usuario não encontrado"
        ));

        return usuario;
    }
}
