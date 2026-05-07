package com.prueba.prueba.controller;


import com.prueba.prueba.dto.request.factura.FacturaRequestDTO;
import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;
import com.prueba.prueba.service.FacturaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    @PostMapping
    public ResponseEntity<FacturaResponseDTO> crearFactura(@Valid @RequestBody FacturaRequestDTO request) {
        FacturaResponseDTO response = facturaService.crearFactura(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<FacturaResponseDTO>> obtenerFacturas(@RequestParam(required = false) Integer clienteId) {
        List<FacturaResponseDTO> response = facturaService.obtenerFacturas(clienteId);
        return ResponseEntity.ok(response);
    }
}
