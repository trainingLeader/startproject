package com.bksexample.startproject.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bksexample.startproject.domain.Usuario;

@Controller
@RequestMapping("/usuarios")
public class UsuariosController {
    private final List<Usuario> usuarios = List.of(
        new Usuario("Ana", "ADMIN"),
        new Usuario("Luis", "USUARIO"),
        new Usuario("Juan", "ADMIN"),
        new Usuario("Carlos", "INVITADO"),
        new Usuario("María", "USUARIO"),
        new Usuario("Pedro", "ADMIN"),
        new Usuario("Laura", "USUARIO")
    );

    @GetMapping
    public String listarUsuarios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            Model model) {

        int start = page * size;
        int end = Math.min(start + size, usuarios.size());

        List<Usuario> usuariosPagina = usuarios.subList(start, end);

        int totalPages = (int) Math.ceil((double) usuarios.size() / size);

        model.addAttribute("usuarios", usuariosPagina);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);

        return "usuarios";
    }
}
