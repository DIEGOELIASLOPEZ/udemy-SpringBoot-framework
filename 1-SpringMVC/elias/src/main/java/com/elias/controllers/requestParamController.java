package com.elias.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.expression.Arrays;

import com.elias.dto.ParamDto;
import com.elias.dto.ParamMixtoDto;

import jakarta.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/params")
public class requestParamController {

    @GetMapping("/foo")
    public ParamDto foo(@RequestParam(required = false, defaultValue = "Mensaje por Defecto") String message) {
        ParamDto paramDto = new ParamDto();
        paramDto.setMessage(message);
        return paramDto;
    }

    @GetMapping("/bar")
    public ParamMixtoDto bar(@RequestParam String text, @RequestParam Integer code) {

        ParamMixtoDto paramDto = new ParamMixtoDto();
        paramDto.setMessage(text);
        paramDto.setCode(code);

        return paramDto;
    }

    @GetMapping("/request")
    public ParamMixtoDto reques(HttpServletRequest rquest) {
        ParamMixtoDto params = new ParamMixtoDto();
        Integer code = 10;
        try {
            code = Integer.parseInt(rquest.getParameter("code"));
        } catch (NumberFormatException e) {
            // TODO: handle exception
        }
        params.setCode(code);
        params.setMessage(rquest.getParameter("text"));
        return params;
    }

    @GetMapping("/params2")
    public ParamDto parametro2(@RequestParam String param) {
        ParamDto paramDto = new ParamDto();

        paramDto.setMessage(param);

        return paramDto;
    }

}
