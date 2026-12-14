package com.elias.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping({ "", "/", "/home" })
    public String redirect() {
        return "redirect:/details-model";
    }
    @GetMapping("/index" )
    public String forward() {
        return "forward:/details-model";
    }

}
