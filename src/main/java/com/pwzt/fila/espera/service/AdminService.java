package com.pwzt.fila.espera.service;

import com.pwzt.fila.espera.infrastruct.dto.MessageDTO;
import com.pwzt.fila.espera.infrastruct.dto.PatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.QueueDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponseCallPatientDTO;
import com.pwzt.fila.espera.infrastruct.entity.History;
import com.pwzt.fila.espera.infrastruct.entity.Patient;
import com.pwzt.fila.espera.infrastruct.entity.PatientQueue;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import com.pwzt.fila.espera.infrastruct.repository.HistoryRepositry;
import com.pwzt.fila.espera.infrastruct.repository.PatientQueueRepository;
import com.pwzt.fila.espera.infrastruct.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RequiredArgsConstructor
@Service

public class AdminService {

    private final PatientQueueRepository queueRepository;
    private final PatientRepository patientRepository;
    private final HistoryRepositry historyRepositry;
    private final RabbitTemplate rabbitTemplate;
    private final MetricService metricService;

    public List<PatientDTO> listAllQueuePatients(Category category){
        List<Patient> patientList = patientRepository.listWaitingPatientByCategory(category);
        List<PatientDTO> patientDtoList = new ArrayList<>();

        for(Patient p : patientList){
            patientDtoList.add(new PatientDTO(
                    p.getId(),
                    p.getName(),
                    metricService.getQueuePosition(p),
                    p.getPriority()
            ));
        }

        patientDtoList.sort(Comparator.comparing(PatientDTO::position));

        return patientDtoList;
    }

    public List<QueueDTO> getAllQueueMetrics(){
        List<PatientQueue> allQueues = queueRepository.findAll();
        List<QueueDTO> queueDTOList = new ArrayList<>();

        for(PatientQueue q : allQueues){
            long avaregeWaintigSeconds = metricService.getAvaregeWaitingTime(q.getCategory());
            Duration d = Duration.ofSeconds(avaregeWaintigSeconds);

            String avaregeWaintingTime = String.format("%02dm %02ds", d.toMinutes(), d.toSecondsPart());

            queueDTOList.add(new QueueDTO(
                    q.getCategory(),
                    q.getTotalAttended(),
                    avaregeWaintingTime
            ));
        }

        return queueDTOList;
    }

    public ResponseCallPatientDTO callNextQueuePatient(Category category){
        MessageDTO message = (MessageDTO) rabbitTemplate.receiveAndConvert(category.getQueueName());

        if(message == null) throw new RuntimeException("Não há pacientes nessa fila");

        Patient patient = patientRepository.findById(message.patientId()).orElseThrow();
        PatientQueue queue = queueRepository.findByCategory(patient.getCategory());
        History history = new History(patient.getId(), patient.getTimestampIn());

        patient.setTimestampOut(LocalDateTime.now());
        patient.setStatus(Status.ATTENDED);

        Duration d = Duration.between(patient.getTimestampIn(), patient.getTimestampOut());
        long secondsDifference = d.getSeconds();

        queue.updateMetrics(secondsDifference);

        patientRepository.save(patient);
        historyRepositry.save(history);
        queueRepository.save(queue);

        return new ResponseCallPatientDTO(patient.getId(), patient.getName());
    }

}
