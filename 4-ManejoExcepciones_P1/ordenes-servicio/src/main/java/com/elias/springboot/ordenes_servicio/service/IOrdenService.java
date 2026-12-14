package com.elias.springboot.ordenes_servicio.service;

import java.util.List;
import java.util.Optional;

import com.elias.springboot.ordenes_servicio.models.OrdenServicio;

public interface IOrdenService {

    List<OrdenServicio> findAll();

    Optional<OrdenServicio> findById(Long id);

}
