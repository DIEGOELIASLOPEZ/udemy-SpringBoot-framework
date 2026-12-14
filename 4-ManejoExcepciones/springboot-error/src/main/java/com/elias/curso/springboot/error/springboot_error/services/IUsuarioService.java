package com.elias.curso.springboot.error.springboot_error.services;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.User;

import com.elias.curso.springboot.error.springboot_error.models.domain.Usuario;

public interface IUsuarioService {

    List<Usuario> findAll();

    Optional<Usuario> findById(Long id);

}
