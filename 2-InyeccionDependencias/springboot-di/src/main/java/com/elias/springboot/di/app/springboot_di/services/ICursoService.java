package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;

import com.elias.springboot.di.app.springboot_di.models.Curso;

public interface ICursoService {

    List<Curso> findAll();

    Curso findById(Long id);

}
