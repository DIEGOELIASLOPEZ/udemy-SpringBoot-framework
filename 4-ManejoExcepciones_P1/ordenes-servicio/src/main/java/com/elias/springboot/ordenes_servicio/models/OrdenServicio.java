package com.elias.springboot.ordenes_servicio.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrdenServicio {

    private Long id;
    private String team;
    private Double cost;
    private java.time.Duration horasEstimadas;
    private Tecnico tecnico;

}
