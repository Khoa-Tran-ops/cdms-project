package com.cdms.cdms.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tools.jackson.databind.JsonNode;

public record InventoryProductRequest(
        @NotBlank
        @Size(max = 100)
        String productId,
        @NotBlank
        @Size(max = 255)
        String productName,
        @Size(max = 100)
        String sku,
        @Size(max = 100)
        String partnerSku,
        String description,
        @Size(max = 100)
        String color,
        @Size(max = 100)
        String size,
        Boolean active,
        @Size(max = 50)
        String assetType,
        @NotNull
        JsonNode units,
        @NotNull
        JsonNode categories,
        @NotNull
        JsonNode productBundles,
        @NotNull
        JsonNode productBarcodes
) {
}