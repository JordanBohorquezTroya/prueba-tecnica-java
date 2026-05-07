package com.prueba.prueba.mapper;

import com.prueba.prueba.dto.request.cliente.ClienteRequestDTO;
import com.prueba.prueba.dto.response.cliente.ClienteResponseDTO;
import com.prueba.prueba.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper {

    Cliente toEntity(ClienteRequestDTO request);
    ClienteResponseDTO toDTO(Cliente cliente);
    List<ClienteResponseDTO> toDTOList(List<Cliente> clientes);

}
