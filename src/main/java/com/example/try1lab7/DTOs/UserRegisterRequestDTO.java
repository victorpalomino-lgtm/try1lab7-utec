package com.example.try1lab7.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserRegisterRequestDTO {

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ser un email válido")
    private String email;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = ".*[A-Z].*", message = "El nombre debe contener al menos una letra mayúscula")
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(regexp = ".*[A-Z].*", message = "El apellido debe contener al menos una letra mayúscula")
    private String lastName;

    @NotBlank(message = "La contraseña es obligatoria")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$",
            message = "La contraseña debe tener mínimo 8 caracteres, al menos una letra y un número")
    private String password;
}
