package com.centroweg.drivefast.app.cliente.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteUpdateDTO(
        @NotBlank(message = "O nome deve ser preenchido")
        String nome,
        @NotBlank(message = "O email deve ser preenchido")
        String email
) {
}
