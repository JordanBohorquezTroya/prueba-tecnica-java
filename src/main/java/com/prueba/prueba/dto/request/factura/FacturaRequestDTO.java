package com.prueba.prueba.dto.request.factura;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record FacturaRequestDTO(
        @NotBlank(message = "Numero factura obligatorio")
        String numeroFactura,

        @NotNull(message = "Cliente obligatorio")
        Integer clienteId,

        @NotEmpty(message = "Debe existir detalle")
        List<DetalleFacturaRequestDTO> detalles
) {
}