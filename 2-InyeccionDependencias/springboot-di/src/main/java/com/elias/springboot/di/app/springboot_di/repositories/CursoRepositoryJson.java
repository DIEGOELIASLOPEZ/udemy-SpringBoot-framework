package com.elias.springboot.di.app.springboot_di.repositories;
import org.springframework.core.io.Resource;
import java.util.Arrays;
import java.util.List;

import com.elias.springboot.di.app.springboot_di.models.Curso;

import tools.jackson.databind.ObjectMapper;

public class CursoRepositoryJson implements iCursoRepository {

    private List<Curso> cursos;

    public CursoRepositoryJson(Resource resource) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            cursos = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Curso[].class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Curso> findAll() {
        return cursos;
    }

    @Override
    public Curso findById(Long id) {
        return cursos.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst().orElse(null);
    }

}
