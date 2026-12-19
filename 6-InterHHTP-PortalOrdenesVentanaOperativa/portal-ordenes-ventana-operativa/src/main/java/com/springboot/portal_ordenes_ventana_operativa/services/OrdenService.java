package com.springboot.portal_ordenes_ventana_operativa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.portal_ordenes_ventana_operativa.exceptions.OrdenNoEncontradaException;
import com.springboot.portal_ordenes_ventana_operativa.models.Orden;
import com.springboot.portal_ordenes_ventana_operativa.repositories.IOrdenRepository;

@Service
public class OrdenService implements IOrdenService {

    public final IOrdenRepository repository;

    public OrdenService(IOrdenRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Orden> findAll() {
        return repository.findAll();
    }

    @Override
    public Orden findById(Long id) {
        Orden orden = repository.findById(id);

        if (orden == null) {
            throw new OrdenNoEncontradaException("Orden no encontrada con id: " + id);

        } else {
            return orden;
        }
    }

}
