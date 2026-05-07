package com.prueba.prueba.endpoint;

import com.prueba.prueba.service.FacturaService;
import com.prueba.prueba.service.FacturaServiceSoap;
import com.prueba.prueba.soap.request.ObtenerFacturasRequest;
import com.prueba.prueba.soap.response.ObtenerFacturasResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class FacturaEndpoint {

    private static final String NAMESPACE_URI = "http://prueba.com/facturas";
    private final FacturaServiceSoap facturaServiceSoap;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ObtenerFacturasRequest")
    @ResponsePayload
    public ObtenerFacturasResponse obtenerFacturas(@RequestPayload ObtenerFacturasRequest request) {
        return facturaServiceSoap.obtenerFacturas(request.getClienteId());
    }
}