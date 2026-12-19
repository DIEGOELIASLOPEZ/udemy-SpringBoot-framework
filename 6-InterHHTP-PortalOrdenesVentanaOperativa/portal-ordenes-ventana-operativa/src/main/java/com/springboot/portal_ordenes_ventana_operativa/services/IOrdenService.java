package com.springboot.portal_ordenes_ventana_operativa.services;

import java.util.List;

import com.springboot.portal_ordenes_ventana_operativa.models.Orden;

public interface IOrdenService {
    public List<Orden> findAll();

    public Orden findById(Long id);
}
