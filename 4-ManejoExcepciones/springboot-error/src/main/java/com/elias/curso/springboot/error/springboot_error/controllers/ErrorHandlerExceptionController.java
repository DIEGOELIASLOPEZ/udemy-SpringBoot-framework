package com.elias.curso.springboot.error.springboot_error.controllers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.elias.curso.springboot.error.springboot_error.exceptions.UserNotFoundException;
import com.elias.curso.springboot.error.springboot_error.models.ErroDto;

import io.micrometer.core.ipc.http.HttpSender;

@RestControllerAdvice
public class ErrorHandlerExceptionController {

    @ExceptionHandler({ ArithmeticException.class })
    public ResponseEntity<ErroDto> divisionByZero(Exception ex) {

        ErroDto error = new ErroDto(
                ex.getMessage(),
                "Error de division cero",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                new Date());

        return ResponseEntity.internalServerError().body(error);
    }

    @ExceptionHandler({ NoHandlerFoundException.class })
    public ResponseEntity<ErroDto> notFoundException(NoHandlerFoundException ex) {

        ErroDto error = new ErroDto(
                ex.getMessage(),
                "Ruta no Encontrada",
                HttpStatus.NOT_FOUND.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
    }

    @ExceptionHandler({ NumberFormatException.class })
    public Map<String, String> NumberFormatException(Exception ex) {

        Map<String, String> error = new HashMap<>();
        error.put("date", new Date().toString());
        error.put("error", "El formato no es numerico");
        error.put("mensaje", ex.getMessage());
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value() + "");

        return error;
    }

    @ExceptionHandler({ NullPointerException.class, HttpMessageNotWritableException.class,
            UserNotFoundException.class })
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> userNotFoundException(Exception ex) {

        Map<String, Object> error = new HashMap<>();
        error.put("date", new Date());
        error.put("error", "Usuario o rol no existe");
        error.put("message", ex.getMessage());
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

        return error;
    }
}
