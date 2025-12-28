package com.orchestrator.service.api;

import com.orchestrator.service.core.domain.Producer;
import com.orchestrator.service.infrastructure.messaging.RabbitMQConfig;
import com.orchestrator.service.infrastructure.repository.ProducerRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate; // Importar
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/producers")
public class ProducerController {

    private final ProducerRepository repository;
    private final RabbitTemplate rabbitTemplate; // Injeção do Broker

    public ProducerController(ProducerRepository repository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    public ResponseEntity<Producer> create(@RequestBody Producer producer) {
        // 1. Salva no Banco de Dados
        Producer savedProducer = repository.save(producer);

        // 2. Envia para o RabbitMQ (O evento distribuído)
        // Usamos o nome da Exchange e a Routing Key que definimos no RabbitMQConfig
        rabbitTemplate.convertAndSend(
            RabbitMQConfig.EXCHANGE_NAME, 
            "system.metrics.new_producer", 
            "New agent registered: " + savedProducer.getHostname()
        );

        return ResponseEntity.ok(savedProducer);
    }
}