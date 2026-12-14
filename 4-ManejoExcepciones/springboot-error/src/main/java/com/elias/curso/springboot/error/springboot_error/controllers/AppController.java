package com.elias.curso.springboot.error.springboot_error.controllers;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.curso.springboot.error.springboot_error.exceptions.UserNotFoundException;
import com.elias.curso.springboot.error.springboot_error.models.domain.Usuario;
import com.elias.curso.springboot.error.springboot_error.services.IUsuarioService;
import com.elias.curso.springboot.error.springboot_error.services.UsuarioService;

import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class AppController {

    private IUsuarioService service;

    public AppController(IUsuarioService service) {
        this.service = service;
    }

    @GetMapping("/app")
    public String index() {
        int val2 = 100 / 0;
        int value = Integer.parseInt("10x");
        System.out.println(value);
        System.out.println(val2);
        return "ok 200";
    }

    @GetMapping("/user")
    public List<Usuario> findAllUser() {
        return service.findAll();
    }


    @GetMapping("/user/{id}")
    public Usuario findByIdUser(@PathVariable Long id) {
        Usuario user = service.findById(id).orElseThrow(()-> new UserNotFoundException("Error Usuario no EXITE"));
        if(user == null){
            // throw new UserNotFoundException("Error Usuario no EXITE");
        }
        System.out.println(user.getName());
        return user;
    }

}
