package com.prueba.prueba.dto.request.cliente;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
        @NotBlank(message = "La identificacion es obligatoria")
        String identificacion,
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,
        @NotBlank(message = "El correo es obligatorio")
        String correo,
        String direccion
) {
}