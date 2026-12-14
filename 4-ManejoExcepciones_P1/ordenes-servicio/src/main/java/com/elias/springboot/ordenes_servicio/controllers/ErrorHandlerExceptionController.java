package com.elias.springboot.ordenes_servicio.controllers;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.elias.springboot.ordenes_servicio.exceptions.NoFoundOrder;
import com.elias.springboot.ordenes_servicio.models.ErrorDto;

@RestControllerAdvice
public class ErrorHandlerExceptionController {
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
    @ExceptionHandler(NoFoundOrder.class)
    public ResponseEntity<ErrorDto> status404(NoFoundOrder e) {
        ErrorDto error = new ErrorDto(
                e.getMessage(),
                "No se encontró el recurso solicitado",
                HttpStatus.NOT_FOUND.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // Status 505
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorDto> status505(NullPointerException e) {

        ErrorDto error = new ErrorDto(
                e.getMessage(),
                "No pudimos completar tu solicitud porque la versión de conexión utilizada no es compatible con el servidor",
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                new Date());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
