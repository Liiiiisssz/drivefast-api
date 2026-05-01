package com.centroweg.drivefast.app.veiculo.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record VeiculoUpdateDTO(
        @NotNull(message = "O valor da diaria deve ser preenchido")
        BigDecimal valorDiaria
) {
}
