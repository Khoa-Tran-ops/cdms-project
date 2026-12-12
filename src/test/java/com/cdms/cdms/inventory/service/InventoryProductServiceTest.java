package com.cdms.cdms.inventory.service;

import com.cdms.cdms.common.exception.ResourceNotFoundException;
import com.cdms.cdms.inventory.dto.InventoryProductRequest;
import com.cdms.cdms.inventory.entity.InventoryProduct;
import com.cdms.cdms.inventory.repository.InventoryProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class InventoryProductServiceTest {

    private final InventoryProductRepository repository = mock(InventoryProductRepository.class);
    private final InventoryProductService service = new InventoryProductService(repository);

    @BeforeEach
    void stubSave() {
        when(repository.save(any(InventoryProduct.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void getsAllProducts() {
        InventoryProduct product = product("desk-1", "Desk");
        when(repository.findAll()).thenReturn(List.of(product));

        var response = service.getProducts();

        assertEquals(1, response.size());
        assertEquals("desk-1", response.getFirst().productId());
    }

    @Test
    void getsProductById() {
        UUID id = UUID.randomUUID();
        InventoryProduct product = product("desk-1", "Desk");
        product.setId(id);
        when(repository.findById(id)).thenReturn(Optional.of(product));

        var response = service.getProductById(id);

        assertEquals(id, response.id());
        assertEquals("Desk", response.productName());
    }

    @Test
    void createsProduct() {
        when(repository.existsByProductId("desk-1")).thenReturn(false);

        var response = service.createProduct(request("desk-1", "Desk"));

        assertEquals("desk-1", response.productId());
        assertEquals("Desk", response.productName());
        assertEquals(true, response.active());
        verify(repository).save(any(InventoryProduct.class));
    }

    @Test
    void updatesProduct() {
        UUID id = UUID.randomUUID();
        InventoryProduct product = product("old-id", "Old name");
        product.setId(id);
        when(repository.findById(id)).thenReturn(Optional.of(product));
        when(repository.existsByProductIdAndIdNot("desk-1", id)).thenReturn(false);

        var response = service.updateProduct(id, request("desk-1", "Desk"));

        assertEquals("desk-1", response.productId());
        assertEquals("Desk", response.productName());
    }

    @Test
    void deletesProduct() {
        UUID id = UUID.randomUUID();
        InventoryProduct product = product("desk-1", "Desk");
        product.setId(id);
        when(repository.findById(id)).thenReturn(Optional.of(product));

        service.deleteProduct(id);

        verify(repository).delete(product);
    }

    @Test
    void rejectsDuplicateProductId() {
        when(repository.existsByProductId("desk-1")).thenReturn(true);

        assertThrows(ResponseStatusException.class,
                () -> service.createProduct(request("desk-1", "Desk")));
    }

    @Test
    void rejectsMissingProduct() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.getProductById(id));
    }

    private InventoryProduct product(String productId, String productName) {
        InventoryProduct product = new InventoryProduct();
        product.setProductId(productId);
        product.setProductName(productName);
        product.setActive(true);
        return product;
    }

    private InventoryProductRequest request(String productId, String productName) {
        return new InventoryProductRequest(
                productId, productName, null, null, null, null, null,
                null, null, null, null, null, null
        );
    }
}