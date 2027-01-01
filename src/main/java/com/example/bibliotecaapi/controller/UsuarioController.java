package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.dto.UsuarioSelecaoDTO;
import com.example.bibliotecaapi.model.Perfil;
import com.example.bibliotecaapi.security.UsuarioAutenticadoService;
import com.example.bibliotecaapi.service.UsuarioService;
import com.example.bibliotecaapi.dto.UsuarioRespostaDTO;
import com.example.bibliotecaapi.dto.UsuarioCadastroDTO;
import com.example.bibliotecaapi.dto.LoginDTO;
import jakarta.validation.Valid;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")

public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioAutenticadoService usuarioAutenticadoService;

    public UsuarioController(
            UsuarioService usuarioService,
            UsuarioAutenticadoService usuarioAutenticadoService
    ){
        this.usuarioService = usuarioService;
        this.usuarioAutenticadoService = usuarioAutenticadoService;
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

    @PostMapping("/{id}/perfil")
    public ResponseEntity<Void> atualizarPerfil(
            @PathVariable Long id,
            @RequestBody Perfil novoPerfil,
            @RequestHeader("X-User-Id") Long currentUserId
            ){
        usuarioService.definirPerfil(id, novoPerfil, currentUserId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/selecao")
    public ResponseEntity<List<UsuarioSelecaoDTO>> listarParaSelecao(
            @RequestParam(required = false) String nome,
            @RequestHeader("X-User-Id") Long usuarioId
    ){
        List<UsuarioSelecaoDTO> usuarios = usuarioService.listarParaSelecao(nome, usuarioId);
        return ResponseEntity.ok(usuarios);
    }
}
