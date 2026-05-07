package com.prueba.prueba.dto.response.factura;

import java.math.BigDecimal;

public record DetalleFacturaResponseDTO(
        Integer id,
        String productoNombre,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal
) {
}