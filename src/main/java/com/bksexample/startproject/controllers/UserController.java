package com.bksexample.startproject.controllers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bksexample.startproject.domain.models.User;
import com.bksexample.startproject.domain.models.dtos.UserDto;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @GetMapping("/welcome")
    public Map<String, Object> getWelcomeMessage() {
        User user = new User("Johlver","Pardo","jjpardo@gmail.com");
        Map<String,Object> body = new HashMap<>();
        body.put("title", "Desarrollando con Spring boot BKS Educate");
        body.put("user", user);
        return body;
    }
    @GetMapping("/veruser")
    public UserDto geUserDto() {
        UserDto userDto = new UserDto();
        User user = new User("Johlver","Pardo","jjpardo@gmail.com");
        userDto.setTitle("Usuario registrado");
        userDto.setUser(user);
        return userDto;
    }
        @GetMapping("/list-array-details")
    public List<User> listarraydetails(){
        User user = new User("Juan","Perez");
        User userA = new User("Camilo","Hernandez");
        User userB = new User("Martha","Estupiñan");
        List<User> lstUsers = Arrays.asList(user,userA,userB);
        return lstUsers;
    } 
}
