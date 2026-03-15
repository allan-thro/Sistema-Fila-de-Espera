package com.pwzt.fila.espera;

import com.pwzt.fila.espera.infrastruct.entity.PatientQueue;
import com.pwzt.fila.espera.infrastruct.enumerator.Category;
import com.pwzt.fila.espera.infrastruct.repository.PatientQueueRepository;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    @Bean
    CommandLineRunner startDataBase(PatientQueueRepository queueRepository){
        return args -> {
            for(Category category : Category.values()){
                if(queueRepository.existsByCategory(category)) continue;

                PatientQueue queue = new PatientQueue(category);
                queueRepository.save(queue);
            }
        };
    }

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
