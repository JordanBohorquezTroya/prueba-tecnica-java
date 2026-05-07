package com.prueba.prueba.dto.request.factura;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DetalleFacturaRequestDTO(
        @NotBlank(message = "Producto obligatorio")
        String productoNombre,

        @NotNull(message = "Cantidad obligatoria")
        Integer cantidad,

        @NotNull(message = "Precio obligatorio")
        BigDecimal precioUnitario
) {
}