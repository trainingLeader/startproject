package com.bksexample.startproject.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bksexample.startproject.domain.models.User;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model model) {
        User user = new User("Johlver","Pardo","jjpardo@gmail.com");
        model.addAttribute("title", "Desarrollando con Spring boot BKS Educate");
        model.addAttribute("user", user);
        return "index";
    }
}
