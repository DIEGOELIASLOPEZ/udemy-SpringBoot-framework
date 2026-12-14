package com.elias.springboot.di.app.springboot_di.repositories;

import java.util.List;

import com.elias.springboot.di.app.springboot_di.models.Membership;

public interface IMembershipReposotory {

    public List<Membership> findAll();

    public Membership findAllById(Long id);

}
