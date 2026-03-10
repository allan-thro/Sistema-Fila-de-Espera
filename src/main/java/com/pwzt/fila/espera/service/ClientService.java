package com.pwzt.fila.espera.service;

import com.pwzt.fila.espera.infrastruct.dto.MessageDTO;
import com.pwzt.fila.espera.infrastruct.dto.RequestInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponseInsertPatientDTO;
import com.pwzt.fila.espera.infrastruct.dto.ResponsePositionDTO;
import com.pwzt.fila.espera.infrastruct.entity.History;
import com.pwzt.fila.espera.infrastruct.entity.Patient;
import com.pwzt.fila.espera.infrastruct.enumerator.Status;
import com.pwzt.fila.espera.infrastruct.repository.HistoryRepositry;
import com.pwzt.fila.espera.infrastruct.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
@Service

public class ClientService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    private final PatientRepository patientRepository;
    private final HistoryRepositry historyRepositry;
    private final MetricService metricService;

    @Transactional
    public ResponseInsertPatientDTO insertPatient(RequestInsertPatientDTO patientDto){
        Patient patient = new Patient(patientDto);
        patientRepository.save(patient);

        MessageDTO messageDto = new MessageDTO(
                patient.getId(),
                patient.getCategory()
        );

        String routingKey = patient.getCategory().getRoutingKey();
        String queueName = patient.getCategory().getQueueName();

        rabbitTemplate.convertAndSend(
                queueName,
                routingKey,
                message -> {
                    message.getMessageProperties().setPriority(patient.getPriority().getValue());
                    return message;
                }
        );

        long position = metricService.getQueuePosition(patient);

        return new ResponseInsertPatientDTO(patient.getId(), position);
    }

    public ResponsePositionDTO consultPatientPosition(UUID id){
        Patient patient = patientRepository.findById(id).orElseThrow();

        long avarageSeconds = metricService.getAvaregeWaitingTime(patient.getCategory());
        long position = metricService.getQueuePosition(patient);
        avarageSeconds *= position;

        Duration d = Duration.ofSeconds(avarageSeconds);
        String estimatedTime = String.format("%02dm %02ds", d.toMinutes(), d.toSecondsPart());

        return new ResponsePositionDTO(position, estimatedTime);
    }

    public void cancelPatientQueue(UUID id){
        Patient patient = patientRepository.findById(id).orElseThrow();
        patient.setTimestampOut(LocalDateTime.now());
        patient.setStatus(Status.CANCELED);

        History history = new History(patient.getId(), patient.getTimestampIn());

        patientRepository.save(patient);
        historyRepositry.save(history);
    }

}
