package com.prueba.prueba.soap.response;

import com.prueba.prueba.soap.model.FacturaSOAP;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ObtenerFacturasResponse", namespace = "http://prueba.com/facturas")
public class ObtenerFacturasResponse {
    @XmlElement(name = "facturas")
    private List<FacturaSOAP> facturas = new ArrayList<>();
}