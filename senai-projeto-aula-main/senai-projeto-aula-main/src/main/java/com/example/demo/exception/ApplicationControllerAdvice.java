package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ApplicationControllerAdvice {

    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    // @ResponseStatus: Garante que a resposta HTTP terá o status 404.
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFoundException(ProdutoNaoEncontradoException ex) {
        return ex.getMessage();
    }
}
