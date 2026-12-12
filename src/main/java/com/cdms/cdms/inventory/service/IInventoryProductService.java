package com.cdms.cdms.inventory.service;

import com.cdms.cdms.inventory.dto.InventoryProductRequest;
import com.cdms.cdms.inventory.dto.InventoryProductResponse;

import java.util.List;
import java.util.UUID;

public interface IInventoryProductService {
    List<InventoryProductResponse> getProducts();
    InventoryProductResponse getProductById(UUID id);
    InventoryProductResponse createProduct(InventoryProductRequest request);
    InventoryProductResponse updateProduct(UUID id, InventoryProductRequest request);
    void deleteProduct(UUID id);
}
