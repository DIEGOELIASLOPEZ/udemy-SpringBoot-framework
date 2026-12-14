package com.elias.springboot.di.app.springboot_di.services;

import java.util.List;

import com.elias.springboot.di.app.springboot_di.models.Membership;

public interface IMembershipService {
    List<Membership> findAll();

    Membership findById(Long id);

}
