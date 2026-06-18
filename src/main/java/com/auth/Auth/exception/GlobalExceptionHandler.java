package com.auth.Auth.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationExceptions(MethodArgumentNotValidException ex){
        Map<String,String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errores.put(error.getField(),error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(SinAutorizacionException.class)
    public ResponseEntity<Map<String,String>> handleSinAutorizacionException(SinAutorizacionException ex){
        Map<String,String> error = new LinkedHashMap<>();
        error.put("error",ex.getMessage());
        return ResponseEntity.status(401).body(error);
    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<Map<String,String>> handleUsuarioNoEncontradoException(UsuarioNoEncontradoException ex){
        Map<String,String> error = new LinkedHashMap<>();
        error.put("error",ex.getMessage());
        return ResponseEntity.status(404).body(error);
    }
}
