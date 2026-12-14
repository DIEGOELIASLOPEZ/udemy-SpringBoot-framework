package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.elias.springboot.di.app.springboot_di.models.Curso;
import com.elias.springboot.di.app.springboot_di.repositories.iCursoRepository;

@Service
public class CursoService implements ICursoService {

    private Environment environment;
    private iCursoRepository repository;

    public CursoService(iCursoRepository repository, Environment environment) {
        this.repository = repository;
        this.environment = environment;
    }
    // public CursoService(@Qualifier("courseMemory") iCursoRepository repository, Environment environment) {
    //     this.repository = repository;
    //     this.environment = environment;
    // }

    @Override
    public List<Curso> findAll() {
        return repository.findAll().stream().map(c -> {

            // Obtener descuento con variable .propierties
            Double priceDiscount = c.getPrice() * environment.getProperty("config.course.discount", Double.class);

            // Inmutabilidad
            Curso newCurso = (Curso) c.clone();
            newCurso.setPrice(priceDiscount);

            return newCurso;
        }).collect(Collectors.toList());
    }

    @Override
    public Curso findById(Long id) {
        return repository.findById(id);
    }

}
