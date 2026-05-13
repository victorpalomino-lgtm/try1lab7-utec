package com.example.try1lab7.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe ser un email válido")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = ".*[A-Z].*", message = "El nombre debe contener al menos una letra mayúscula")
    @Column(nullable = false)
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Pattern(regexp = ".*[A-Z].*", message = "El apellido debe contener al menos una letra mayúscula")
    @Column(nullable = false)
    private String lastName;

    @NotBlank(message = "La contraseña es obligatoria")
    @Column(nullable = false)
    private String password;
}