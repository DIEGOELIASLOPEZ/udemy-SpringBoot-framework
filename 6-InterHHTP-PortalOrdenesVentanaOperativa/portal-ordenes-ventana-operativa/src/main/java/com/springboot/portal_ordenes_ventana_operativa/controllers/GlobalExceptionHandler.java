package com.springboot.portal_ordenes_ventana_operativa.controllers;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.springboot.portal_ordenes_ventana_operativa.dto.ErrorDto;
import com.springboot.portal_ordenes_ventana_operativa.exceptions.OrdenNoEncontradaException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Status 400
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDto> status400(MethodArgumentTypeMismatchException e) {
        ErrorDto error = new ErrorDto(
                e.getMessage(),
                "El parámetro enviado tiene un formato inválido",
                HttpStatus.BAD_REQUEST.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    // Status 404
    @ExceptionHandler(OrdenNoEncontradaException.class)
    public ResponseEntity<ErrorDto> status404(OrdenNoEncontradaException e) {
        ErrorDto error = new ErrorDto(
                e.getMessage(),
                "No se encontró el recurso solicitado",
                HttpStatus.NOT_FOUND.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Status 500
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorDto> status500(NullPointerException e) {
        ErrorDto error = new ErrorDto(
                e.getMessage(),
                "Error interno inesperado al procesar la solicitud",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}