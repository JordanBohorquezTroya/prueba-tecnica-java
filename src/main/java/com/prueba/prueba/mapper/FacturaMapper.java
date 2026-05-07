package com.prueba.prueba.mapper;

import com.prueba.prueba.dto.request.factura.FacturaRequestDTO;
import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;
import com.prueba.prueba.model.Factura;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {ClienteMapper.class, DetalleFacturaMapper.class})
public interface FacturaMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "totalSinImpuestos", ignore = true)
    @Mapping(target = "impuestos", ignore = true)
    @Mapping(target = "importeTotal", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    Factura toEntity(FacturaRequestDTO request);


    @Mapping(source = "cliente", target = "cliente")
    @Mapping(source = "detalles", target = "detalles")
    FacturaResponseDTO toDTO(Factura factura);

    List<FacturaResponseDTO> toDTOList(List<Factura> facturas);
}