package com.cdms.cdms.inventory.service;

import com.cdms.cdms.common.exception.ResourceNotFoundException;
import com.cdms.cdms.inventory.dto.InventoryProductRequest;
import com.cdms.cdms.inventory.dto.InventoryProductResponse;
import com.cdms.cdms.inventory.entity.InventoryProduct;
import com.cdms.cdms.inventory.repository.InventoryProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class InventoryProductService implements IInventoryProductService {
    private final InventoryProductRepository inventoryProductRepository;

    public InventoryProductService(InventoryProductRepository inventoryProductRepository) {
        this.inventoryProductRepository = inventoryProductRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<InventoryProductResponse> getProducts() {
        return inventoryProductRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryProductResponse getProductById(UUID id) {
        return toResponse(findProduct(id));
    }

    @Override
    @Transactional
    public InventoryProductResponse createProduct(InventoryProductRequest request) {
        if (inventoryProductRepository.existsByProductId(request.productId())) {
            throw duplicateProductId(request.productId());
        }

        InventoryProduct product = new InventoryProduct();
        applyRequest(product, request);
        return toResponse(inventoryProductRepository.save(product));
    }

    @Override
    @Transactional
    public InventoryProductResponse updateProduct(UUID id, InventoryProductRequest request) {
        InventoryProduct product = findProduct(id);
        if (inventoryProductRepository.existsByProductIdAndIdNot(request.productId(), id)) {
            throw duplicateProductId(request.productId());
        }

        applyRequest(product, request);
        return toResponse(inventoryProductRepository.save(product));
    }

    @Override
    @Transactional
    public void deleteProduct(UUID id) {
        inventoryProductRepository.delete(findProduct(id));
    }

    private InventoryProduct findProduct(UUID id) {
        return inventoryProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    private void applyRequest(InventoryProduct product, InventoryProductRequest request) {
        product.setProductId(request.productId());
        product.setProductName(request.productName());
        product.setSku(request.sku());
        product.setPartnerSku(request.partnerSku());
        product.setDescription(request.description());
        product.setColor(request.color());
        product.setSize(request.size());
        product.setActive(request.active() == null ? true : request.active());
        product.setAssetType(request.assetType());
        product.setUnits(request.units());
        product.setCategories(request.categories());
        product.setProductBundles(request.productBundles());
        product.setProductBarcodes(request.productBarcodes());
    }

    private InventoryProductResponse toResponse(InventoryProduct product) {
        return new InventoryProductResponse(
                product.getId(),
                product.getProductId(),
                product.getProductName(),
                product.getSku(),
                product.getPartnerSku(),
                product.getDescription(),
                product.getColor(),
                product.getSize(),
                product.getActive(),
                product.getAssetType(),
                product.getUnits(),
                product.getCategories(),
                product.getProductBundles(),
                product.getProductBarcodes(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    private ResponseStatusException duplicateProductId(String productId) {
        return new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Product already exists with productId: " + productId
        );
    }
}
