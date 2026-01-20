package com.bksexample.startproject.controllers;


import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bksexample.startproject.domain.UsersAuth;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @ModelAttribute("roles")
    public List<String> roles() {
        return List.of("ADMIN", "USUARIO", "INVITADO");
    }

    @GetMapping("/form")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new UsersAuth());
        return "formulario";
    }
}
