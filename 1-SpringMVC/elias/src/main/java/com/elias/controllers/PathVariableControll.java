package com.elias.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elias.dto.ParamDto;
import com.elias.dto.ParamMixtoDto;
import com.elias.models.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/var")
public class PathVariableControll {

    @Value("${config.username}")
    private String username;

    @Value("${config.code}")
    private Integer code;

    @Value("${config.message}")
    private String message;

    @Value("${config.listOfValue}")
    private List<String> listOfValue;

    @Value("#{'${config.listOfValue}'.toUpperCase()}")
    private String valueString;

    @Value("#{ '${config.listOfValue}'.toUpperCase().split(',')}")
    private List<String> valueList;

    @Value("#{${config.valuesMap}}")
    private Map<String, Object> valuesMap;

    @Value("#{${config.valuesMap}.product}")
    private String product;

    @Autowired 
    private Environment environment;

    @GetMapping("/baz/{message}")
    public ParamDto baz(@PathVariable String message) {
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }

    @GetMapping("/mix/{product}/{id}")
    public Map<String, Object> mixPathVaribale(@PathVariable String product, @PathVariable Long id) {

        Map<String, Object> json = new HashMap<>();

        json.put("product", product);
        json.put("id", id);

        return json;
    }

    @GetMapping("/pathvariable/{message}")
    public ParamDto pathVariable(@PathVariable String message) {

        ParamDto paramDto = new ParamDto();
        paramDto.setMessage(message);

        return paramDto;

    }

    @GetMapping("/pathvariable2/{param1}/{param2}")
    public Map<String, Object> pathVariableMultiple(@PathVariable String param1, @PathVariable Long param2) {
        Map<String, Object> params = new HashMap<>();

        params.put("producto", param1);
        params.put("precio", param2);

        return params;
    }

    // Metodo Post
    @PostMapping("/create")
    public User create(@RequestBody User user) {

        user.setName(user.getName().toUpperCase());

        return user;
    }

    @GetMapping("/values")
    public Map<String, Object> values() {
        Map<String, Object> json = new HashMap<>();

        json.put("username", username);
        json.put("code", code);
        json.put("message", message);
        json.put("message2", environment.getProperty("config.message"));
        json.put("code2", environment.getProperty("config.code"));
        json.put("code3", Integer.parseInt(environment.getProperty("config.code")));
        json.put("code4", environment.getProperty("config.code", Integer.class));
        json.put("listOfValue", listOfValue);
        json.put("valueList", valueList);
        json.put("valueString", valueString);
        json.put("valuesMap", valuesMap);
        json.put("product", product);

        return json;
    }

}
