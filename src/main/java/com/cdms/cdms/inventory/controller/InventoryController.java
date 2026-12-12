package com.cdms.cdms.inventory.controller;

import com.cdms.cdms.inventory.dto.InventoryProductRequest;
import com.cdms.cdms.inventory.dto.InventoryProductResponse;
import com.cdms.cdms.inventory.service.IInventoryProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/inventory/products")
public class InventoryController {

    private final IInventoryProductService inventoryProductService;

    public InventoryController(IInventoryProductService inventoryProductService) {
        this.inventoryProductService = inventoryProductService;
    }

    @GetMapping
    public List<InventoryProductResponse> getProducts() {
        return inventoryProductService.getProducts();
    }

    @GetMapping("/{id}")
    public InventoryProductResponse getProductById(@PathVariable UUID id) {
        return inventoryProductService.getProductById(id);
    }

    @PostMapping
    public ResponseEntity<InventoryProductResponse> createProduct(
            @Valid @RequestBody InventoryProductRequest request
    ) {
        InventoryProductResponse product = inventoryProductService.createProduct(request);
        return ResponseEntity.created(URI.create("/api/inventory/products/" + product.id())).body(product);
    }

    @PutMapping("/{id}")
    public InventoryProductResponse updateProduct(
            @PathVariable UUID id,
            @Valid @RequestBody InventoryProductRequest request
    ) {
        return inventoryProductService.updateProduct(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        inventoryProductService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
