package com.centroweg.drivefast.app.cliente.dto;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String cnh,
        String email
) {
}
