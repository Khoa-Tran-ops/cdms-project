package com.cdms.cdms.ingestion.polling.entity;

import com.cdms.cdms.ingestion.polling.enums.PollingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "polling_checkpoints",
        schema = "cdms",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_polling_source_endpoint",
                        columnNames = {"source", "endpoint"}
                )
        }
)
public class PollingCheckpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50)
    private String source;

    @Column(nullable = false, length = 255)
    private String endpoint;

    @Column(name = "cursor_value", columnDefinition = "TEXT")
    private String cursorValue;

    @Column(name = "last_success_at")
    private Instant lastSuccessAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PollingStatus status = PollingStatus.IDLE;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}