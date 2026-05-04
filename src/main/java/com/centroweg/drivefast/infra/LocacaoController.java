package com.centroweg.drivefast.infra;

import com.centroweg.drivefast.app.locacao.LocacaoService;
import com.centroweg.drivefast.app.locacao.dto.LocacaoCreateDTO;
import com.centroweg.drivefast.app.locacao.dto.LocacaoResponseDTO;
import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locacoes")
@RequiredArgsConstructor
public class LocacaoController {
    private final LocacaoService service;

    @GetMapping
    public ResponseEntity<List<LocacaoResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping
    public ResponseEntity<LocacaoResponseDTO> save(@RequestBody LocacaoCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.realizarLocacao(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MensagemDTO> delete(@PathVariable Long id){
        return ResponseEntity.ok(service.delete(id));
    }
}
