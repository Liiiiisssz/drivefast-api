package com.centroweg.drivefast.app.locacao;

import com.centroweg.drivefast.app.locacao.dto.LocacaoResponseDTO;
import com.centroweg.drivefast.domain.entities.Locacao;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LocacaoMapper {

    public LocacaoResponseDTO toResponse(Locacao locacao){
        return new LocacaoResponseDTO(
                locacao.getId(),
                locacao.getDias(),
                locacao.getValorTotal(),
                locacao.getCliente().getNome(),
                locacao.getVeiculo().getModelo()
        );
    }

    public List<LocacaoResponseDTO> toResponseList(List<Locacao> locacoes){
        return locacoes.stream()
                .map(this::toResponse)
                .toList();
    }
}
