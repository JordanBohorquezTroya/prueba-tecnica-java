package com.prueba.prueba.service.impl;

import com.prueba.prueba.dto.request.factura.DetalleFacturaRequestDTO;
import com.prueba.prueba.dto.request.factura.FacturaRequestDTO;
import com.prueba.prueba.dto.response.factura.FacturaResponseDTO;
import com.prueba.prueba.exception.ResourceGenericException;
import com.prueba.prueba.mapper.DetalleFacturaMapper;
import com.prueba.prueba.mapper.FacturaMapper;
import com.prueba.prueba.model.Cliente;
import com.prueba.prueba.model.DetalleFactura;
import com.prueba.prueba.model.Factura;
import com.prueba.prueba.repository.ClienteRepository;
import com.prueba.prueba.repository.FacturaRepository;
import com.prueba.prueba.service.FacturaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final ClienteRepository clienteRepository;
    private final FacturaMapper facturaMapper;
    private final DetalleFacturaMapper detalleFacturaMapper;

    @Transactional
    @Override
    public FacturaResponseDTO crearFactura(FacturaRequestDTO request) {

        if (facturaRepository.existsByNumeroFactura(request.numeroFactura())) {
            throw new ResourceGenericException(HttpStatus.BAD_REQUEST, "La factura ya existe");
        }

        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new ResourceGenericException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));

        Factura factura = facturaMapper.toEntity(request);
        factura.setFecha(LocalDateTime.now());
        factura.setCliente(cliente);

        List<DetalleFactura> detalles = new ArrayList<>();

        BigDecimal subtotal = BigDecimal.ZERO;

        for (DetalleFacturaRequestDTO item : request.detalles()) {
            DetalleFactura detalle = detalleFacturaMapper.toEntity(item);
            detalle.setFactura(factura);
            BigDecimal sub = item.precioUnitario().multiply(BigDecimal.valueOf(item.cantidad()));
            detalle.setSubtotal(sub);
            subtotal = subtotal.add(sub);
            detalles.add(detalle);
        }

        BigDecimal subtotalRedondeado = subtotal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal impuestos = subtotalRedondeado.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotalRedondeado.add(impuestos).setScale(2, RoundingMode.HALF_UP);
        factura.setTotalSinImpuestos(subtotalRedondeado);
        factura.setImpuestos(impuestos);
        factura.setImporteTotal(total);
        factura.setDetalles(detalles);
        Factura facturaGuardada = facturaRepository.save(factura);
        return facturaMapper.toDTO(facturaGuardada);
    }

    @Override
    public List<FacturaResponseDTO> obtenerFacturas(Integer clienteId) {
        List<Factura> facturas;
        if (clienteId != null) {
            facturas = facturaRepository.findByClienteIdWithDetalle(clienteId);
        } else {
            facturas = facturaRepository.findAllWithDetalle();
        }
        return facturaMapper.toDTOList(facturas);
    }
}