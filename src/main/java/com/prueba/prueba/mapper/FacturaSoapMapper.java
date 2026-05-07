package com.prueba.prueba.mapper;

import com.prueba.prueba.dto.response.factura.DetalleFacturaResponseDTO;
import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;
import com.prueba.prueba.soap.model.DetalleFacturaSOAP;
import com.prueba.prueba.soap.model.FacturaSOAP;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface FacturaSoapMapper {
    FacturaSOAP toSoap(FacturaResponseDTO dto);
    List<FacturaSOAP> toSoapList(List<FacturaResponseDTO> dto);
    DetalleFacturaSOAP toSoap(DetalleFacturaResponseDTO dto);
    List<DetalleFacturaSOAP> toSoapDetalleList(List<DetalleFacturaResponseDTO> dto);
}