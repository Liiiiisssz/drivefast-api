package com.centroweg.drivefast.app.cliente.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteCreateDTO(
        @NotBlank(message = "O nome deve ser preenchido")
        String nome,
        @NotBlank(message = "A CNH deve ser preenchida")
        String cnh,
        @NotBlank(message = "O email deve ser preenchido")
        String email
) {
}
