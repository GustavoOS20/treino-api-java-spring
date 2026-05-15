package com.gustavoProject.TreinoApi.exception;

import com.gustavoProject.TreinoApi.exception.classException.DadosNaoEncontradosException;
import com.gustavoProject.TreinoApi.exception.classException.ErroAoInserirDados;
import com.gustavoProject.TreinoApi.exception.modelErr.ErroResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ManipuladorDeErrosGlobal {
    @ExceptionHandler(DadosNaoEncontradosException.class)
    public ResponseEntity<ErroResponse> handleDadosNaoEncontradosException(DadosNaoEncontradosException ex, HttpServletRequest request) {
        ErroResponse erroResponse = new ErroResponse(
                java.time.LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString() != null ? request.getQueryString() :
                "Recurso não encontrado"
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erroResponse);
    }

    @ExceptionHandler(ErroAoInserirDados.class)
    public ResponseEntity<ErroResponse> handleErroAoInserirDados(ErroAoInserirDados ex, HttpServletRequest request) {
        ErroResponse erroResponse = new ErroResponse(
                java.time.LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString() != null ? request.getQueryString() :
                "Erro ao inserir dados"
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erroResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleGenericException(Exception ex, HttpServletRequest request) {
        ErroResponse erroResponse = new ErroResponse(
                java.time.LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocorreu um erro inesperado: " + ex.getMessage(),
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString() != null ? request.getQueryString() :
                "Erro interno do servidor"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erroResponse);
    }
}
