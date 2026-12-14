package com.elias.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.elias.dto.UserDto;
import com.elias.models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController()
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details")
    public Map<String, Object> details() {

        Map<String, Object> body = new HashMap<>();
        body.put("title", "Hola Mundo En SpringBoot");
        body.put("name", "Elías");
        body.put("lastName", "López");

        return body;
    }

    // Usando el componente Model
    @GetMapping("/details-model")
    public Map<String, Object> detailsModel() {

        Map<String, Object> body = new HashMap<>();

        User usuario1 = new User("Elias", "Lopez", 23);
        User usuario2 = new User("Diego", "Martinez", 22);

        body.put("title", "Datos de Usuario");
        body.put("user1", usuario1);
        body.put("user2", usuario2);

        return body;
    }

    // Usando DTO
    @GetMapping("/details-dto")
    public UserDto detailsDto() {
        // Map<String, Object> body = new HashMap<>();

        User user = new User("Elías", "Lopez", 23);
        UserDto userDto = new UserDto(user);

        return userDto;
    }

    @GetMapping("/list")
    public List<User> list() {
        User user1 = new User("Elias", "Lopez", 23,"elias2012@email.com");
        User user2 = new User("Diego", "Martinez", 19, "die_elias2012@hotmail.com");
        User user3 = new User("Frida", "Carcamo", 23, "frida@meencantas.com");

        List<User> users = Arrays.asList(user1, user2, user3);

        return users;
    }


    

    

}
