package com.pwzt.fila.espera.service;


import com.pwzt.fila.espera.infrastruct.entity.Patient;
import com.pwzt.fila.espera.infrastruct.entity.PatientQueue;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.repository.PatientQueueRepository;
import com.pwzt.fila.espera.infrastruct.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service

public class MetricService {

    private final PatientQueueRepository queueRepository;
    private final PatientRepository patientRepository;

    public long getQueuePosition(Patient patient){
        List<Patient> patientList = patientRepository.listWaitingPatientByCategory(patient.getCategory());
        long pos = 0;

        for(Patient p : patientList){
            if(p.getId().equals(patient.getId())) continue;

            if(p.getPriority().getValue() > patient.getPriority().getValue()) pos++;
            else if(p.getPriority().getValue() == patient.getPriority().getValue()
            && p.getTimestampIn().isBefore(patient.getTimestampIn())){
                pos++;
            }
        }

        return pos + 1;
    }

    public long getAvaregeWaitingTime(Category category){
        PatientQueue queue = queueRepository.findByCategory(category);
        return queue.getTotalAttended() / queue.getTotalWaitingTime();
    }

    public long getTotalAttended(Category category){
        PatientQueue queue = queueRepository.findByCategory(category);
        return queue.getTotalAttended();
    }

}
