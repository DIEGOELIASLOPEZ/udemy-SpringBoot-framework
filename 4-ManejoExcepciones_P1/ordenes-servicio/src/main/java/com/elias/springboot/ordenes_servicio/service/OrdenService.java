package com.elias.springboot.ordenes_servicio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.elias.springboot.ordenes_servicio.models.OrdenServicio;

@Service
public class OrdenService implements IOrdenService {

    private final List<OrdenServicio> orden;

    public OrdenService(@Qualifier("output") List<OrdenServicio> orden) {
        this.orden = orden;
    }

    @Override
    public List<OrdenServicio> findAll() {
        return orden;
    }

    @Override
    public Optional<OrdenServicio> findById(Long id) {
        return orden.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst();
    }

}
