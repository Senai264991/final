
package com.example.demo.handler;

import com.example.demo.exception.ProdutoNaoEncontradoException;
import com.example.demo.model.ErroDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    public ResponseEntity<ErroDTO> handleProdutoNaoEncontrado(ProdutoNaoEncontradoException ex) {
        System.err.println("exceção de negocio (404): " + ex.getMessage());

        ErroDTO erro = new ErroDTO();
        erro.setStatus(HttpStatus.NOT_FOUND.value());
        erro.setErro("Not Found");
        erro.setMensagem(ex.getMessage());
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroDTO> handleValidationException(MethodArgumentNotValidException ex) {
        List<String> erros = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .toList();

        ErroDTO erro = new ErroDTO();
        erro.setStatus(HttpStatus.BAD_REQUEST.value());
        erro.setErro("Bad Request");
        erro.setMensagem("falha na validação: " + String.join(", ", erros));

        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler (Exception.class)
    public ResponseEntity<ErroDTO> handleGenericError(Exception ex) {
        ex.printStackTrace();


        ErroDTO erro = new ErroDTO();
        erro.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        erro.setErro("internal server Error");
        erro.setMensagem("Ocorreu um erro inesperado no servidor.");
        return new ResponseEntity<>(erro, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
