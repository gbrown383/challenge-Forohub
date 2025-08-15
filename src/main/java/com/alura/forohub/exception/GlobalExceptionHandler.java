package com.alura.forohub.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<String> manejarApiException(ApiException ex) {
        return ResponseEntity.badRequest().body(ex.getMensaje());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> manejarExcepcion(Exception ex) {
        return ResponseEntity.internalServerError().body(ex.getMessage());
    }
}
