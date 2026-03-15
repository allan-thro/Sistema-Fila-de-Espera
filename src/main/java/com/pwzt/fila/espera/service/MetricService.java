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

        System.out.println(patientList);
        System.out.println("teste");
        for(Patient p : patientList){
            if(p.getId().equals(patient.getId())) continue;
            System.out.println(p);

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

        if(queue.getTotalAttended() == 0) return 0;
        return  queue.getTotalWaitingTime() / queue.getTotalAttended();
    }

    public long getTotalAttended(Category category){
        PatientQueue queue = queueRepository.findByCategory(category);
        return queue.getTotalAttended();
    }

}
