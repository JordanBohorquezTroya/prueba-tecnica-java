package com.prueba.prueba.service;

import com.prueba.prueba.dto.request.factura.FacturaRequestDTO;
import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;

import java.util.List;

public interface FacturaService {

    FacturaResponseDTO crearFactura(FacturaRequestDTO request);
    List<FacturaResponseDTO> obtenerFacturas (Integer clienteId);

 }
