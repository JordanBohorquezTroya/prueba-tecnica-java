package com.prueba.prueba.mapper;

import com.prueba.prueba.dto.request.factura.DetalleFacturaRequestDTO;
import com.prueba.prueba.dto.response.factura.DetalleFacturaResponseDTO;
import com.prueba.prueba.model.DetalleFactura;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DetalleFacturaMapper {
    DetalleFactura toEntity(DetalleFacturaRequestDTO request);
    DetalleFacturaResponseDTO toDTO(DetalleFactura detalleFactura);
    List<DetalleFacturaResponseDTO> toDTOList(List<DetalleFactura> detalles);
}