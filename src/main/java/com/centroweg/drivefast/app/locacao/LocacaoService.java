package com.centroweg.drivefast.app.locacao;

import com.centroweg.drivefast.app.locacao.dto.LocacaoCreateDTO;
import com.centroweg.drivefast.app.locacao.dto.LocacaoResponseDTO;
import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import com.centroweg.drivefast.domain.entities.Cliente;
import com.centroweg.drivefast.domain.entities.Locacao;
import com.centroweg.drivefast.domain.entities.Veiculo;
import com.centroweg.drivefast.domain.repository.ClienteRepository;
import com.centroweg.drivefast.domain.repository.LocacaoRepository;
import com.centroweg.drivefast.domain.repository.VeiculoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LocacaoService {
    private final LocacaoRepository repository;
    private final ClienteRepository clienteRepository;
    private final VeiculoRepository veiculoRepository;
    private final LocacaoMapper mapper;

    public List<LocacaoResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public LocacaoResponseDTO realizarLocacao(LocacaoCreateDTO dto){
        Veiculo veiculo = veiculoRepository.findById(dto.veiculoId())
                .orElseThrow(() -> new EntityNotFoundException("Veiculo não encontrado"));
        if(!veiculo.getDisponivel()){
            throw new IllegalArgumentException("Veiculo já alocado");
        }
        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        BigDecimal valorDiaria = veiculo.getValorDiaria();
        BigDecimal valorTotal = valorDiaria.multiply(BigDecimal.valueOf(dto.dias()));
        if(dto.dias() > 6){
            valorTotal = valorTotal.multiply(new BigDecimal("0.90"));
        }

        veiculo.setDisponivel(false);
        veiculoRepository.save(veiculo);

        return mapper.toResponse(repository.save(
                Locacao.builder()
                        .dias(dto.dias())
                        .valorTotal(valorTotal)
                        .cliente(cliente)
                        .veiculo(veiculo)
                        .build()
        ));
    }

    public MensagemDTO delete(Long id){
        Locacao locacao = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Locação nao encontrada"));
        Veiculo veiculo = locacao.getVeiculo();
        veiculo.setDisponivel(true);
        veiculoRepository.save(veiculo);
        repository.deleteById(id);
        return new MensagemDTO("Veiculo devolvido com sucesso");
    }
}
