package com.centroweg.drivefast.app.locacao.dto;

import java.math.BigDecimal;

public record LocacaoResponseDTO(
        Long id,
        Integer dias,
        BigDecimal valorTotal,
        String nomeCliente,
        String modeloVeiculo
) {
}
