package com.centroweg.drivefast.domain.repository.projections.cliente;

import java.math.BigDecimal;

public interface ClienteGastoProjection {
    String getNomeCliente();
    BigDecimal getTotalGasto();
}
