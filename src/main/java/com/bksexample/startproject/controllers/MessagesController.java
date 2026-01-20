package com.bksexample.startproject.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/config")
public class MessagesController {

    @Value("${usuario.nombre.notblank}")
    private String usuario;

    @GetMapping("/info")
    public Map<String, String> obtenerInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("titulo", usuario);

        return response;
    }
}
