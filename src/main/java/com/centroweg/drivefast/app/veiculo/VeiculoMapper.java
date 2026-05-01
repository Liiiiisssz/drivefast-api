package com.centroweg.drivefast.app.veiculo;

import com.centroweg.drivefast.app.veiculo.dto.VeiculoCreateDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoResponseDTO;
import com.centroweg.drivefast.domain.entities.Veiculo;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VeiculoMapper {

    public Veiculo toEntity(VeiculoCreateDTO dto){
        return Veiculo.builder()
                .marca(dto.marca())
                .modelo(dto.modelo())
                .placa(dto.placa())
                .valorDiaria(dto.valorDiaria())
                .build();
    }

    public VeiculoResponseDTO toResponse(Veiculo veiculo){
        return new VeiculoResponseDTO(
                veiculo.getId(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getPlaca(),
                veiculo.getValorDiaria(),
                veiculo.getDisponivel()
        );
    }

    public List<VeiculoResponseDTO> toResponseList(List<Veiculo> veiculos){
        return veiculos.stream()
                .map(this::toResponse)
                .toList();
    }
}
