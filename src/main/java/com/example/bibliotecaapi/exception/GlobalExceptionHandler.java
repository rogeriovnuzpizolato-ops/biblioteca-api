package com.example.bibliotecaapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(LivroNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarLivroNaoEncontrado(LivroNaoEncontradoException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<Map<String, String>> tratarRegraDeNegocio(RegraDeNegocioException ex) {
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(CredencialInvalidaException.class)
    public ResponseEntity<Map<String, String>> tratarCredenciaisInvalidas(CredencialInvalidaException exception){
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", exception.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
     public ResponseEntity <Map<String, Object>> tratarErroValidacao(MethodArgumentNotValidException exception){
       Map<String, List<String>> erros = new HashMap<>();

       for (FieldError erro : exception.getBindingResult().getFieldErrors()){
           String campo = erro.getField();
           String mensagem = erro.getDefaultMessage();

         if(!erros.containsKey(campo)){
             erros.put(campo, new ArrayList<>());
         }
         erros.get(campo).add(mensagem);
       }

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erros", erros));
    }
}
