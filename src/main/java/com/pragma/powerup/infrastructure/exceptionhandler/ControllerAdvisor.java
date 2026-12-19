package com.pragma.powerup.infrastructure.exceptionhandler;

import com.pragma.powerup.domain.exception.PersonaNoEncontradaException;
import com.pragma.powerup.domain.exception.PersonaYaExisteException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ControllerAdvisor {

    private static final String MESSAGE = "message";

    @ExceptionHandler(PersonaNoEncontradaException.class)
    public ResponseEntity<Map<String, String>> handlePersonaNoEncontrada(PersonaNoEncontradaException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(MESSAGE, ex.getMessage()));
    }

    @ExceptionHandler(PersonaYaExisteException.class)
    public ResponseEntity<Map<String, String>> handlePersonaYaExiste(PersonaYaExisteException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(MESSAGE, ex.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrity(DataIntegrityViolationException ignored) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of(MESSAGE, "La persona ya existe o los datos violan una restriccion"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errores.putIfAbsent(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errores);
    }
}
