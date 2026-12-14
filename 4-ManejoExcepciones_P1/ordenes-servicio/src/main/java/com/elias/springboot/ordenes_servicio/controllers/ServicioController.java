package com.elias.springboot.ordenes_servicio.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.springboot.ordenes_servicio.exceptions.NoFoundOrder;
import com.elias.springboot.ordenes_servicio.models.OrdenServicio;
import com.elias.springboot.ordenes_servicio.service.IOrdenService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class ServicioController {

    private IOrdenService service;

    public ServicioController(IOrdenService service) {
        this.service = service;
    }

    @GetMapping("")
    public List<OrdenServicio> findAll() {
        return service.findAll();
    }

    @GetMapping("{id}")
    public OrdenServicio findById(@PathVariable Long id) {
        return service.findById(id)
                .orElseThrow(() -> new NoFoundOrder("La orden no existe"));

    }

}
