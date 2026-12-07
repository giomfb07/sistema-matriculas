package br.pucminas.matriculas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    public record Erro(String mensagem) {
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Erro> tratarApi(ApiException e) {
        return ResponseEntity.status(e.getStatus()).body(new Erro(e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Erro> tratarValidacao(MethodArgumentNotValidException e) {
        String mensagem = e.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(erro -> "Campo '" + erro.getField() + "': " + erro.getDefaultMessage())
                .orElse("Requisição inválida.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Erro(mensagem));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Erro> tratarCorpoInvalido(HttpMessageNotReadableException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new Erro("Corpo da requisição inválido (verifique datas e valores)."));
    }
}
