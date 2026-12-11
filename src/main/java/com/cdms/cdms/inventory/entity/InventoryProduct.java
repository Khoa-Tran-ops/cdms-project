package com.cdms.cdms.inventory.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import tools.jackson.databind.JsonNode;

@Entity
@Table(name = "products", schema = "inventory")
@Getter
@Setter
public class InventoryProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "product_id", nullable = false, unique = true, length = 100)
    private String productId;

    @Column(name = "product_name", nullable = false, length = 255)
    private String productName;

    @Column(length = 100)
    private String sku;

    @Column(name = "partner_sku", length = 100)
    private String partnerSku;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 100)
    private String color;

    @Column(length = 100)
    private String size;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "asset_type", length = 50)
    private String assetType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private JsonNode units;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private JsonNode categories;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "product_bundles", columnDefinition = "jsonb", nullable = false)
    private JsonNode productBundles;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "product_barcodes", columnDefinition = "jsonb", nullable = false)
    private JsonNode productBarcodes;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}