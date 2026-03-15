package com.pwzt.fila.espera.controller;

import com.pwzt.fila.espera.infrastruct.dto.PatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.QueueDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponseCallPatientDTO;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor

@RequestMapping("/admin")
@RestController

public class AdminController {

    private final AdminService adminService;

    @GetMapping("/queue/{category}")
    public ResponseEntity<List<PatientDTO>> listAllPatientInQueue(@PathVariable Category category){
        return ResponseEntity.ok().body(adminService.listAllQueuePatients(category));
    }

    @PostMapping("/queue/{category}/next")
    public ResponseEntity<ResponseCallPatientDTO> callNextPatient(@PathVariable Category category){
        return ResponseEntity.ok().body(adminService.callNextQueuePatient(category));
    }

    @GetMapping("/queue/metrics")
    public ResponseEntity<List<QueueDTO>> getAllQueueMetrics(){
        return ResponseEntity.ok().body(adminService.getAllQueueMetrics());
    }

}
