package com.centroweg.drivefast.domain.repository;

import com.centroweg.drivefast.domain.entities.Locacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocacaoRepository extends JpaRepository<Locacao, Long> {

    @Query("""
            SELECT l
            FROM Locacao l
            WHERE l.cliente_id = :id
            """)
    List<Locacao> buscarPeloIdCliente(@Param("id") Long id);
}
