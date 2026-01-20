package com.bksexample.startproject.domain.models.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UsuarioDto {
    @NotBlank(message = "{usuario.nombre.notblank}")
    private String nombre;

    @Email(message = "{usuario.email.invalid}")
    @NotBlank(message = "{usuario.email.notblank}")
    private String email;

    @Min(value = 18, message = "{usuario.edad.min}")
    @Max(value = 99, message = "{usuario.edad.max}")
    private int edad;
}
