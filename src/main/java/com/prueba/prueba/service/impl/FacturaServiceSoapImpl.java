package com.prueba.prueba.service.impl;

import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;
import com.prueba.prueba.mapper.FacturaSoapMapper;
import com.prueba.prueba.service.FacturaService;
import com.prueba.prueba.service.FacturaServiceSoap;
import com.prueba.prueba.soap.response.ObtenerFacturasResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaServiceSoapImpl implements FacturaServiceSoap {

    private final FacturaService facturaService;
    private final FacturaSoapMapper facturaSoapMapper;

    @Override
    public ObtenerFacturasResponse obtenerFacturas(Integer clienteId) {
        System.out.println(clienteId);
        List<FacturaResponseDTO> facturasDTO = facturaService.obtenerFacturas(clienteId);
        ObtenerFacturasResponse response = new ObtenerFacturasResponse();
        response.getFacturas().addAll(facturaSoapMapper.toSoapList(facturasDTO));
        return response;
    }
}