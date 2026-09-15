package com.example.bibliotecaapi.exception;

public class RegraDeNegociosException extends RuntimeException{
    public class RegraDeNegocioException extends RuntimeException {
        public RegraDeNegocioException(String mensagem) {
            super(mensagem);
        }
    }
}
