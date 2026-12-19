package com.springboot.portal_ordenes_ventana_operativa.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Tecnico {

    private Long id;
    private String nombre;
    private String especialidad;
}
