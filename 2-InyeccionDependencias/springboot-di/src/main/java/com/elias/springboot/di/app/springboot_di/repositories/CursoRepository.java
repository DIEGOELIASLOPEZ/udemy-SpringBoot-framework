package com.elias.springboot.di.app.springboot_di.repositories;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.elias.springboot.di.app.springboot_di.models.Curso;

@Repository("courseMemory")
public class CursoRepository implements iCursoRepository {

    private List<Curso> cursos;

    public CursoRepository() {
        cursos = Arrays.asList(
                new Curso(1L, "Temas Selecto de Computacion", "Jose Miguel", 5000D),
                new Curso(2L, "Temas Especial de Base de Datos", "Ordonñéz", 8000D),
                new Curso(3L, "MicroControladores", "Candelario", 10000D));
    }

    @Override
    public List<Curso> findAll() {
        return cursos;
    }

    @Override
    public Curso findById(Long id) {
        return cursos
                .stream().filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }

}
