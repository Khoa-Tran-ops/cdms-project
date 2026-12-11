package com.cdms.cdms.change.entity;

import com.cdms.cdms.change.enums.ChangeType;
import com.cdms.cdms.change.enums.IngestionMethod;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
        name = "product_changes",
        schema = "cdms",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_product_change_version",
                        columnNames = {"product_state_id", "version"}
                )
        }
)
public class ProductChange {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_state_id", nullable = false)
    private ProductState productState;

    @Column(nullable = false)
    private Long version;

    @Enumerated(EnumType.STRING)
    @Column(name = "change_type", nullable = false, length = 30)
    private ChangeType changeType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "changed_fields", nullable = false, columnDefinition = "jsonb")
    private JsonNode changedFields;

    @Column(nullable = false, length = 50)
    private String source;

    @Enumerated(EnumType.STRING)
    @Column(name = "ingestion_method", nullable = false, length = 30)
    private IngestionMethod ingestionMethod;

    @Column(name = "detected_at", nullable = false, updatable = false)
    private Instant detectedAt;

    @PrePersist
    protected void onCreate() {
        detectedAt = Instant.now();
    }
}
