package com.springboot.portal_ordenes_ventana_operativa.models;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Orden {

    private Long id;
    private String folio;
    private String descripcion;
    private String estado;
    private Integer minutosEstimados;
    private LocalDateTime fechaCreacion;
    private Tecnico tecnico;

}
