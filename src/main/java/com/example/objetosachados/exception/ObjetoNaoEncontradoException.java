package com.example.objetosachados.exception;

public class ObjetoNaoEncontradoException extends RuntimeException {
    public ObjetoNaoEncontradoException(Long id) {
        super("Objeto achado não encontrado com id " + id);
    }
}