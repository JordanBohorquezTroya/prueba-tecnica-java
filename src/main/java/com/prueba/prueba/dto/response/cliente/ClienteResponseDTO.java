package com.prueba.prueba.dto.response.cliente;

public record ClienteResponseDTO(
        Integer id,
        String identificacion,
        String nombre,
        String correo,
        String direccion
) {
}
