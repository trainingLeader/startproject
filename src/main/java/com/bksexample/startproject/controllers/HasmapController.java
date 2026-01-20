package com.bksexample.startproject.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HasmapController {
    @GetMapping("/hashmap")
    public String home(Model model) {
        Map<String, Object> datos = new HashMap<>();
        
        datos.put("mensaje", "Bienvenido a Spring Boot con Thymeleaf");
        datos.put("nombre", "Johlver Jose Pardo");
        datos.put("profesion", "Ingeniero FullStack");
        
        // Agregamos algunos datos adicionales para demostrar el uso del Map
        datos.put("experiencia", 5);
        datos.put("tecnologias", new String[]{"Java", "Spring", "JavaScript", "Angular"});
        
        model.addAttribute("datos", datos);
        return "hashmap"; // Nombre de la vista Thymeleaf (hashmap.html)
    }
}
