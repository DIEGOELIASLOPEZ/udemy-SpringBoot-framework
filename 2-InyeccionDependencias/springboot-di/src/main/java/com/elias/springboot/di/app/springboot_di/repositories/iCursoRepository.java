package com.elias.springboot.di.app.springboot_di.repositories;

import java.util.List;

import com.elias.springboot.di.app.springboot_di.models.Curso;

public interface iCursoRepository {

    public List<Curso> findAll();

    public Curso findById(Long id);
}
