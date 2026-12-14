package com.elias.curso.springboot.error.springboot_error.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.elias.curso.springboot.error.springboot_error.models.domain.Usuario;

@Service
public class UsuarioService implements IUsuarioService {

    private final List<Usuario> usuarios;

    public UsuarioService(@Qualifier("usuariosList") List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public List<Usuario> findAll() {
        return usuarios;
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst();
    }
}