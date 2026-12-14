package com.elias.springboot.di.app.springboot_di.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.springboot.di.app.springboot_di.models.Curso;
import com.elias.springboot.di.app.springboot_di.services.ICursoService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private ICursoService service;

    public CursoController(ICursoService service) {
        this.service = service;
    }

    @GetMapping("")
    public List<Curso> findAll(){
        return service.findAll();
    }
    

    @GetMapping("/{id}")
    public Curso findById(@PathVariable Long id){
        return service.findById(id);
    }
    



}
