package com.orchestrator.service.infrastructure.messaging;

import com.orchestrator.service.domain.model.SystemMetric;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class TaskConsumer {
    public static final List<SystemMetric> metricsHistory = new CopyOnWriteArrayList<>();

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void consume(String message) {
        metricsHistory.add(new SystemMetric("Arch-Agent-C++", message));
    }
}