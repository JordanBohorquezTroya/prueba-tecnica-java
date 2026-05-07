package com.prueba.prueba.service;

import com.prueba.prueba.dto.request.cliente.ClienteRequestDTO;
import com.prueba.prueba.dto.response.cliente.ClienteResponseDTO;

public interface ClienteService {
     ClienteResponseDTO crearCliente (ClienteRequestDTO clienteRequestDTO);
}
