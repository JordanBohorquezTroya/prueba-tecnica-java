package com.prueba.prueba.service.impl;


import com.prueba.prueba.dto.request.cliente.ClienteRequestDTO;
import com.prueba.prueba.dto.response.cliente.ClienteResponseDTO;
import com.prueba.prueba.exception.ResourceGenericException;
import com.prueba.prueba.mapper.ClienteMapper;
import com.prueba.prueba.model.Cliente;
import com.prueba.prueba.repository.ClienteRepository;
import com.prueba.prueba.service.ClienteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteMapper clienteMapper;
    private final ClienteRepository clienteRepository;

    @Override
    public ClienteResponseDTO crearCliente(ClienteRequestDTO request) {
        if (clienteRepository.existsByIdentificacion(request.identificacion())) {
            throw new ResourceGenericException(HttpStatus.BAD_REQUEST, "La identificacion ya existe");
        }
        if (clienteRepository.existsByCorreo(request.correo())) {
            throw new ResourceGenericException(HttpStatus.BAD_REQUEST, "El correo ya existe");
        }
        Cliente cliente = clienteMapper.toEntity(request);
        Cliente clienteGuardado = clienteRepository.save(cliente);
        return clienteMapper.toDTO(clienteGuardado);
    }


}
