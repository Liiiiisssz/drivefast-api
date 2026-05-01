package com.centroweg.drivefast.domain.repository;

import com.centroweg.drivefast.domain.entities.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByDisponivelTrue();

    boolean existsByPlaca(String placa);
}
