package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.dto.TelefoneDTO;
import com.example.bibliotecaapi.service.TelefoneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
