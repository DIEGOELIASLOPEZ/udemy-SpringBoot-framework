package com.elias.springboot.calendar.interceptor.springboot_calender.controllers;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class AppController {

    @GetMapping({ "/foo", "" })
    public ResponseEntity<?> foo(HttpServletRequest request) {
        Map<String, Object> data = new HashMap<>();
        data.put("title", "Bienvenidos al Sistema de atencion al cliente");
        data.put("date", new Date());
        data.put("request", request.getAttribute("message"));

        return ResponseEntity.ok(data);
    }
}
