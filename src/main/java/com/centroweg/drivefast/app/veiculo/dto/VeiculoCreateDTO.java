package com.centroweg.drivefast.app.veiculo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record VeiculoCreateDTO(
        @NotBlank(message = "A marca deve ser preenchida")
        String marca,
        @NotBlank(message = "O modelo deve ser preenchida")
        String modelo,
        @NotBlank(message = "A placa deve ser preenchida")
        String placa,
        @NotNull(message = "O valor da diaria deve ser preenchido")
        BigDecimal valorDiaria
) {
}
