package com.prueba.prueba.dto.response.factura;

import com.prueba.prueba.dto.response.cliente.ClienteResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record FacturaResponseDTO(
        Integer id,
        String numeroFactura,
        LocalDateTime fecha,
        BigDecimal totalSinImpuestos,
        BigDecimal impuestos,
        BigDecimal importeTotal,
        ClienteResponseDTO cliente,
        List<DetalleFacturaResponseDTO> detalles
) {
}