package com.elias.springboot.ordenes_servicio.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tecnico {

    private Long id;
    private String name;
    private String specialty;

}
