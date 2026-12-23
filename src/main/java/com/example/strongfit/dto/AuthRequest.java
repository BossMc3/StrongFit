package com.example.strongfit.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank(message = "Username-ul este obligatoriu")
        String username,

        @NotBlank(message = "Parola este obligatorie")
        String password
) {}