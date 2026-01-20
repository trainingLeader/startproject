package com.bksexample.startproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class indexController {
    @GetMapping("/ic")
    public String home(Model model) {
        model.addAttribute("mensaje", "Bienvenido a Spring Boot con Thymeleaf");
        model.addAttribute("nombre", "Johlver Jose Pardo");
        model.addAttribute("profesion", "Ingeniero FullStack");
        return "index"; // Nombre de la vista Thymeleaf (index.html)
    }
}
