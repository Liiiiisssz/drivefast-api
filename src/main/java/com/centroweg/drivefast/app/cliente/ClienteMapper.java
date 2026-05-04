package com.centroweg.drivefast.app.cliente;

import com.centroweg.drivefast.app.cliente.dto.ClienteCreateDTO;
import com.centroweg.drivefast.app.cliente.dto.ClienteResponseDTO;
import com.centroweg.drivefast.app.cliente.dto.RelatorioGastoDTO;
import com.centroweg.drivefast.domain.entities.Cliente;
import com.centroweg.drivefast.domain.repository.projections.cliente.ClienteGastoProjection;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteCreateDTO dto){
        return Cliente.builder()
                .nome(dto.nome())
                .cnh(dto.cnh())
                .email(dto.email())
                .build();
    }

    public ClienteResponseDTO toResponse(Cliente cliente){
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getCnh(),
                cliente.getEmail()
        );
    }

    public List<ClienteResponseDTO> toResponseList(List<Cliente> clientes){
        return clientes.stream()
                .map(this::toResponse)
                .toList();
    }

    public RelatorioGastoDTO toRelatorioGastoDTO(ClienteGastoProjection projection){
        return new RelatorioGastoDTO(
                projection.getNomeCliente(),
                projection.getTotalGasto()
        );
    }
}
