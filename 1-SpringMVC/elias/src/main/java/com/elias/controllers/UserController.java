package com.elias.controllers;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.elias.models.User;

@Controller
public class UserController {

    @GetMapping("/details")
    public String details(Model model) {

        model.addAttribute("title", "Hola mundo");
        model.addAttribute("name", "Elías");
        model.addAttribute("lastName", "López");

        return "details";
    }

    // Usando el componente Model
    @GetMapping("/details-model")
    public String detailsModel(Model model) {

        User user1 = new User("Elias", "Lopez", 23);
        User user2 = new User("Diego", "Martinez", 22);

        model.addAttribute("title", "Componente Model en Thymeleaf");
        model.addAttribute("user1", user1);
        model.addAttribute("user2", user2);

        return "details-model";
    }


    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("title", " Lista de Usuarios");
        return "list";
    }
    

    @ModelAttribute("/users")
    public List<User> usersModelAtribute() {
        List users = Arrays.asList(
                new User("Elias", "López", 23),
                new User("Diego", "Lopez", 22, "diego@gmail.com"),
                new User("Frida", "Carcamo", 23, "me@encantas.com"));

        return users;

    }

    @GetMapping("/details-model-list")
    public String userList(Model model) {

        User user1 = new User("Elias", "Lopez", 23);
        User user2 = new User("Diego", "Martinez", 19);
        User user3 = new User("Frida", "Carcamo", 23, "me@encantas.com");

        List<User> users = Arrays.asList(user1, user2, user3);
        model.addAttribute("users", users);

        List<Array> usersList = new ArrayList<>();
        model.addAttribute("usersList", usersList);

        return "details-model-list";
    }

    @GetMapping("/list-foreach")
    public String listForeach(Model model) {

        List users = Arrays.asList(
                new User("Elias", "López", 23),
                new User("Diego", "Lopez", 22, "diego@gmail.com"),
                new User("Frida", "Carcamo", 23, "me@encantas.com"));

        model.addAttribute("users", users);
        return "list-foreach";
    }

}
