package com.pwzt.fila.espera.controller;

import com.pwzt.fila.espera.infrastruct.dto.RequestInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponseInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponsePositionDTO;
import com.pwzt.fila.espera.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor

@RequestMapping("/client")
@RestController

public class ClientController {

    private final ClientService clientService;

    @PostMapping("/queue")
    public ResponseEntity<ResponseInsertPatientDTO> insertPatient(@RequestBody @Valid RequestInsertPatientDTO insertDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.insertPatient(insertDto));
    }

    @GetMapping("/queue/{id}/position")
    public ResponseEntity<ResponsePositionDTO> findPatientPossition(@PathVariable UUID id){
        return ResponseEntity.ok().body(clientService.consultPatientPosition(id));
    }

    @DeleteMapping("/queue/{id}")
    public ResponseEntity<Void> deletePatientFromQueue(@PathVariable UUID id){
        clientService.cancelPatientQueue(id);
        return ResponseEntity.ok().build();
    }

}
