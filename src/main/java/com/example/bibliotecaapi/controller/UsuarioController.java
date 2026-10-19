package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.service.UsuarioService;
import com.example.bibliotecaapi.dto.UsuarioRespostaDTO;
import com.example.bibliotecaapi.dto.UsuarioCadastroDTO;
import com.example.bibliotecaapi.dto.LoginDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")

public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioRespostaDTO> cadastrar(
            @Valid @RequestBody UsuarioCadastroDTO dados){
        UsuarioRespostaDTO resposta = usuarioService.cadastrar(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioRespostaDTO> login(@Valid @RequestBody LoginDTO dados){
        UsuarioRespostaDTO resposta = usuarioService.autenticar(dados);

        return ResponseEntity.ok(resposta);
    }
}
