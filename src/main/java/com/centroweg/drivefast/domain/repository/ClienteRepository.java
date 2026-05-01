package com.centroweg.drivefast.domain.repository;

import com.centroweg.drivefast.domain.entities.Cliente;
import com.centroweg.drivefast.domain.repository.projections.cliente.ClienteGastoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    @Query(value = """
            SELECT c.nome AS nomeCliente,
            SUM(l.valor_total) AS totalGasto
            FROM cliente c
            INNER JOIN locacao l ON c.id = l.cliente_id
            GROUP BY c.id,
                     c.nome
            """,
            nativeQuery = true)
    List<ClienteGastoProjection> relatorioGastos();

    boolean existsByCnhOrEmail(String cnh, String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
