package com.example.bibliotecaapi.exception;

public class CredencialInvalidaException extends RuntimeException {

    public CredencialInvalidaException(){
        super("E-mail ou Senha invalidos");
    }
}
