package com.springboot.portal_ordenes_ventana_operativa.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ErrorDto {

    private String message;
    private String error;
    private int status;
    private Date date;

}
