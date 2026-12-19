package com.springboot.portal_ordenes_ventana_operativa;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.springboot.portal_ordenes_ventana_operativa.models.Orden;
import com.springboot.portal_ordenes_ventana_operativa.models.Tecnico;

@Configuration
public class OrdenAplication implements WebMvcConfigurer {

    private final HandlerInterceptor interceptor;

    public OrdenAplication(@Qualifier("horarioAtencionInterceptor") HandlerInterceptor interceptor) {
        this.interceptor = interceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(interceptor).addPathPatterns("/**");
    }

    @Bean("ordenesIniciales")
    List<Orden> ordenes() {
        Tecnico armando = new Tecnico(1L, "Juan Jimenez", "Hardware y Diagnostico");
        Tecnico ana = new Tecnico(2L, "Ana Torres", "Redes y software");
        Tecnico elias = new Tecnico(3L, "Elias López", "Desarrollo Backend");
        Tecnico aleks = new Tecnico(4L, "Aleks Velazco", "Desarrollo Frontend");
        Tecnico daniela = new Tecnico(5L, "Daniela Tobon", "Base de Datos");

        List<Orden> ordenes = new ArrayList<>(List.of(
                new Orden(1L, "HUIIUBNE", "Reparacion de Equipos de Computo", "Proceso", 120, LocalDateTime.now(),
                        armando),
                new Orden(2L, "RED-204", "Configuracion de VLAN y switch", "Pendiente", 90, LocalDateTime.now(), ana),
                new Orden(3L, "API-109", "Ajuste de endpoint de ordenes", "En revision", 60, LocalDateTime.now(),
                        elias),
                new Orden(4L, "UI-077", "Correccion de tabla operativa", "Proceso", 45, LocalDateTime.now(), aleks),
                new Orden(5L, "DB-312", "Revision de indices en taller", "Completado", 75, LocalDateTime.now(),
                        daniela)));

        return ordenes;
    }
}