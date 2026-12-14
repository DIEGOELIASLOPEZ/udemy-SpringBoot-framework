package com.elias.springboot.ordenes_servicio;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.elias.springboot.ordenes_servicio.models.OrdenServicio;
import com.elias.springboot.ordenes_servicio.models.Tecnico;

@Configuration
public class OrdenesAplication {

    @Bean("output")
    List<OrdenServicio> out() {

        Tecnico carlos = new Tecnico(10L, "Carlos Mendez", "Hardware y diagnóstico");
        Tecnico ana = new Tecnico(11L, "Ana Torres", "Redes y software");

        List<OrdenServicio> ordenes = Arrays.asList(
                new OrdenServicio(1L, "Laptop Dell Latitude 5420", 1250.0, Duration.ofHours(4).plusMinutes(30), carlos),
                new OrdenServicio(2L, "PC Escritorio Gamer", 2100.0, Duration.ofHours(6), ana),
                new OrdenServicio(3L, "Impresora Multifuncional", 650.0, Duration.ofHours(2), null));

        return ordenes;
    }

}
