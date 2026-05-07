package com.prueba.prueba.service;

import com.prueba.prueba.soap.response.ObtenerFacturasResponse;

public interface FacturaServiceSoap {
    ObtenerFacturasResponse obtenerFacturas(Integer clienteId);
}
