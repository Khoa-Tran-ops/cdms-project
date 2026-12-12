package com.cdms.cdms.inventory.repository;

import com.cdms.cdms.inventory.entity.InventoryProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface InventoryProductRepository extends JpaRepository<InventoryProduct, UUID> {
    boolean existsByProductId(String productId);

    boolean existsByProductIdAndIdNot(String productId, UUID id);
}