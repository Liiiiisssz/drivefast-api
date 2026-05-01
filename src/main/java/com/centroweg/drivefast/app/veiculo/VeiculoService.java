package com.centroweg.drivefast.app.veiculo;

import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoCreateDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoResponseDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoUpdateDTO;
import com.centroweg.drivefast.domain.entities.Veiculo;
import com.centroweg.drivefast.domain.repository.VeiculoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VeiculoService {
    private final VeiculoRepository repository;
    private final VeiculoMapper mapper;

    public VeiculoResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Veiculo nao encontrado")));
    }

    public List<VeiculoResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public VeiculoResponseDTO save(VeiculoCreateDTO dto){
        if(repository.existsByPlaca(dto.placa())){
            throw new IllegalArgumentException("Placa já cadastrada");
        }
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public VeiculoResponseDTO update(VeiculoUpdateDTO dto, Long id){
        Veiculo veiculo = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Veiculo nao encontrado"));
        veiculo.setValorDiaria(dto.valorDiaria());
        return mapper.toResponse(repository.save(veiculo));
    }

    public MensagemDTO delete(Long id){
        if(!repository.existsById(id)){
            throw new EntityNotFoundException("Veiculo nao encontrado");
        }
        repository.deleteById(id);
        return new MensagemDTO("Veiculo excluido com sucesso");
    }
}
