package com.prueba.prueba.soap.request;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "ObtenerFacturasRequest", namespace = "http://prueba.com/facturas")
public class ObtenerFacturasRequest {
    @XmlElement(
            namespace = "http://prueba.com/facturas",
            name = "clienteId",
            required = true
    )
    private Integer clienteId;
}