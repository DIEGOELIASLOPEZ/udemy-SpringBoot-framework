package com.elias.springboot.di.app.springboot_di.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.springboot.di.app.springboot_di.models.Membership;
import com.elias.springboot.di.app.springboot_di.services.IMembershipService;

import jakarta.websocket.server.PathParam;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/mList")
public class MembershipController {

    private IMembershipService service;

    public MembershipController(IMembershipService service){
        this.service = service;
    }

    @GetMapping("")
    public List<Membership> findAll() {
        return service.findAll();
    }
    @GetMapping("/{id}")
    public Membership findById(@PathVariable  Long id) {
        return service.findById(id);
    }
    

}
