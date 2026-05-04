package com.centroweg.drivefast.infra;

import com.centroweg.drivefast.app.mensagem.dto.MensagemDTO;
import com.centroweg.drivefast.app.veiculo.VeiculoService;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoCreateDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoResponseDTO;
import com.centroweg.drivefast.app.veiculo.dto.VeiculoUpdateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
@RequiredArgsConstructor
public class VeiculoController {
    private final VeiculoService service;

    @GetMapping
    public ResponseEntity<List<VeiculoResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeiculoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<VeiculoResponseDTO> save(@RequestBody VeiculoCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeiculoResponseDTO> update(@RequestBody VeiculoUpdateDTO dto, @PathVariable Long id){
        return ResponseEntity.ok(service.update(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MensagemDTO> dele(@PathVariable Long id){
        return ResponseEntity.ok(service.delete(id));
    }
}
