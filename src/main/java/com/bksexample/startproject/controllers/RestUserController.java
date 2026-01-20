package com.bksexample.startproject.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bksexample.startproject.domain.UsersAuth;

@RestController
public class RestUserController {
    @GetMapping("/welcome")
    public Map<String, Object> getWelcomeMessage() {
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "¡Bienvenido al mundo del desarrollo backend!");
        response.put("autor", "Johlver Pardo");
        return response;
    }
    @GetMapping("/list-details")
    public List<UsersAuth> listdetails(){
        UsersAuth user = new UsersAuth("Juan","Perez","jperez", "password123", "Admnin");
        UsersAuth userA = new UsersAuth("Camilo","Hernandez","chernandez", "password456", "User");
        UsersAuth userB = new UsersAuth("Martha","Estupiñan","mestupinan", "password789", "User");
        List<UsersAuth> lstUsers = new ArrayList<>();
        lstUsers.add(user);
        lstUsers.add(userA);
        lstUsers.add(userB);
        return lstUsers;
    }
}
