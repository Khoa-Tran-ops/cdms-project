package com.cdms.cdms.inventory.dto;

import jakarta.persistence.Column;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.time.Instant;
import java.util.UUID;

public record InventoryProductResponse(
    UUID id,
    String productId,
    String productName,
    String sku,
    String partnerSku,
    String description,
    String color,
    String size,
    Boolean active,
    String assetType,
    JsonNode units,
    JsonNode categories,
    JsonNode productBundles,
    JsonNode productBarcodes,
    Instant createdAt,
    Instant updatedAt
) {

}
