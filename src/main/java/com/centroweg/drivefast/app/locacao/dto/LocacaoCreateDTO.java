package com.centroweg.drivefast.app.locacao.dto;

import jakarta.validation.constraints.NotNull;

public record LocacaoCreateDTO(
        @NotNull(message = "O ID do cliente deve ser preenchido")
        Long clienteId,
        @NotNull(message = "O ID do veiculo deve ser preenchido")
        Long veiculoId,
        @NotNull(message = "A quantidade de dias deve ser preenchida")
        Integer dias
) {
}
