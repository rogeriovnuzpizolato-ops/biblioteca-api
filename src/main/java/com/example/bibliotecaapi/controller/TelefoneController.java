package com.example.bibliotecaapi.controller;

import com.example.bibliotecaapi.service.TelefoneService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios/{usuarioId}/telefones")
public class TelefoneController {

    private final TelefoneService telefoneService;

    public TelefoneController(TelefoneService telefoneService){
        this.telefoneService = telefoneService;
    }

}
