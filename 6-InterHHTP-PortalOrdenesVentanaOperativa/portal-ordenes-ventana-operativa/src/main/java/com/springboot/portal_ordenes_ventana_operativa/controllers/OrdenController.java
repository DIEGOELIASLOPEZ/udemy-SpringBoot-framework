package com.springboot.portal_ordenes_ventana_operativa.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.portal_ordenes_ventana_operativa.models.Orden;
import com.springboot.portal_ordenes_ventana_operativa.services.IOrdenService;

@RestController
@RequestMapping("/api")
public class OrdenController {

    public final IOrdenService service;

    public OrdenController(IOrdenService service) {
        this.service = service;
    }

    @GetMapping("")
    public List<Orden> findOrder() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Orden findById(@PathVariable Long id) {
        return service.findById(id);
    }

}
