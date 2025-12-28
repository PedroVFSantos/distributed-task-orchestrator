package com.orchestrator.service.core.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "producers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Producer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String hostname;
    
    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "os_version")
    private String osVersion;

    @Builder.Default // <-- Adicione isso para o warning sumir
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();
}