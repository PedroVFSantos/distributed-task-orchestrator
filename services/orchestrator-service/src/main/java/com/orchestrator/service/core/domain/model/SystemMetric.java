package com.orchestrator.service.domain.model;

import java.time.LocalDateTime;

public class SystemMetric {
    private String agentName;
    private String ramData;
    private LocalDateTime timestamp;

    public SystemMetric(String agentName, String ramData) {
        this.agentName = agentName;
        this.ramData = ramData;
        this.timestamp = LocalDateTime.now();
    }
    // Getters e Setters
    public String getAgentName() { return agentName; }
    public String getRamData() { return ramData; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
