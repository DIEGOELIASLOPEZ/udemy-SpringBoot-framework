package com.elias.curso.springboot.error.springboot_error;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.elias.curso.springboot.error.springboot_error.models.domain.Usuario;

@Configuration
public class App {

    @Bean("usuariosList")
    public List<Usuario> usuariosList() {
        return Arrays.asList(
                new Usuario(1L, "Elias", "Lopez"),
                new Usuario(2L, "Frida", "Carcamo"),
                new Usuario(3L, "Diego", "Martinez"));
    }
}