package com.centroweg.drivefast.app.cliente;

import com.centroweg.drivefast.app.cliente.dto.ClienteCreateDTO;
import com.centroweg.drivefast.app.cliente.dto.ClienteResponseDTO;
import com.centroweg.drivefast.app.cliente.dto.ClienteUpdateDTO;
import com.centroweg.drivefast.app.cliente.dto.RelatorioGastoDTO;
import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import com.centroweg.drivefast.domain.entities.Cliente;
import com.centroweg.drivefast.domain.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public ClienteResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encotrado")));
    }

    public List<ClienteResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public ClienteResponseDTO save(ClienteCreateDTO dto){
        if(repository.existsByCnhOrEmail(dto.cnh(), dto.email())){
            throw new IllegalArgumentException("CNH ou Email já estão em uso");
        }
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public ClienteResponseDTO update(ClienteUpdateDTO dto, Long id){
        if(repository.existsByEmailAndIdNot(dto.email(), id)){
            throw new IllegalArgumentException("Email já está em uso");
        }
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        return mapper.toResponse(repository.save(cliente));
    }

    public MensagemDTO delete(Long id){
        if(!repository.existsById(id)){
            throw new EntityNotFoundException("Cliente não encontrado");
        }
        repository.deleteById(id);
        return new MensagemDTO("Cliente excluido com sucesso");
    }

    public List<RelatorioGastoDTO> relatorioGasto(){
        return repository.relatorioGastos().stream()
                .map(mapper::toRelatorioGastoDTO)
                .toList();
    }
}
