package com.springboot.portal_ordenes_ventana_operativa.repositories;

import java.util.List;

import com.springboot.portal_ordenes_ventana_operativa.models.Orden;

public interface IOrdenRepository {

    public List<Orden> findAll();

    public Orden findById(Long id);

}
