package com.prueba.prueba.soap.model;


import jakarta.xml.bind.annotation.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class FacturaSOAP {

    private Integer id;
    private String numeroFactura;
    private String fecha;
    private BigDecimal totalSinImpuestos;
    private BigDecimal impuestos;
    private BigDecimal importeTotal;

    @XmlElement(name = "detalles")
    private List<DetalleFacturaSOAP> detalles = new ArrayList<>();
}