package com.idat.biblioteca.dto;

import lombok.Data;
import java.util.Set;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
    private Set<String> roles; // Ejemplo: ["ADMIN"] o ["USUARIO"]
}