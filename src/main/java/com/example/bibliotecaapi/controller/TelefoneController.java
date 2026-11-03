package com.example.bibliotecaapi.controller;


import com.example.bibliotecaapi.dto.TelefoneDTO;
import com.example.bibliotecaapi.dto.TelefoneRespostaDTO;
import com.example.bibliotecaapi.service.TelefoneService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios/{usuarioId}/telefones")
public class TelefoneController {

    private final TelefoneService telefoneService;

    public TelefoneController(TelefoneService telefoneService){
        this.telefoneService = telefoneService;
    }

    @DeleteMapping("/{telefoneId}")
    public ResponseEntity<Void> excluir(@PathVariable Long usuarioId, @PathVariable Long telefoneId ){
        telefoneService.excluir(usuarioId, telefoneId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Void> adicionar(@PathVariable Long usuarioId, @RequestBody @Valid TelefoneDTO dados){
        telefoneService.adicionar(usuarioId, dados);
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @GetMapping
    public ResponseEntity<List<TelefoneRespostaDTO>> listar(@PathVariable Long usuarioId){
        return ResponseEntity.ok(telefoneService.listarPorUsuario(usuarioId));
    }

    @PutMapping("/{telefoneId}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long usuarioId, @PathVariable Long telefoneId,@RequestBody @Valid TelefoneDTO dados ){
        telefoneService.atualizar(usuarioId, telefoneId, dados);
        return ResponseEntity.noContent().build();
    }

}
