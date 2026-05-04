package com.centroweg.drivefast.infra;

import com.centroweg.drivefast.app.cliente.ClienteService;
import com.centroweg.drivefast.app.cliente.dto.ClienteCreateDTO;
import com.centroweg.drivefast.app.cliente.dto.ClienteResponseDTO;
import com.centroweg.drivefast.app.cliente.dto.ClienteUpdateDTO;
import com.centroweg.drivefast.app.cliente.dto.RelatorioGastoDTO;
import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService service;

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioGastoDTO>> relatorioGastos(){
        return ResponseEntity.ok(service.relatorioGasto());
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> save(@RequestBody ClienteCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> update(@RequestBody ClienteUpdateDTO dto, @PathVariable Long id){
        return ResponseEntity.ok(service.update(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MensagemDTO> delete(@PathVariable Long id){
        return ResponseEntity.ok(service.delete(id));
    }
}
