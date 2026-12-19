package com.springboot.portal_ordenes_ventana_operativa.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.springboot.portal_ordenes_ventana_operativa.models.Orden;

@Repository
public class OrdenRepository implements IOrdenRepository {

    private final List<Orden> ordenes;

    public OrdenRepository(@Qualifier("ordenesIniciales") List<Orden> ordenes) {
        this.ordenes = ordenes;
    }

    @Override
    public List<Orden> findAll() {
        return ordenes;
    }

    @Override
    public Orden findById(Long id) {

        if (id == null) {
            return null;
        }
        return ordenes.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst().orElse(null);
    }

}
