package com.centroweg.drivefast.app.cliente.dto;

import java.math.BigDecimal;

public record RelatorioGastoDTO(
        String nome,
        BigDecimal totalGasto
) {
}
