package com.example.WarehouseService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.WarehouseService.Model.ProductStock;

import java.util.List;

public interface ProductStockRepository extends JpaRepository<ProductStock, Integer> {

    List<ProductStock> findByProductId(String productId);

    ProductStock findByWarehouseIdAndProductId(int warehouseId, String productId);

    // NEW: For CRUD + delete-all-when-warehouse-deleted
    List<ProductStock> findByWarehouseId(int warehouseId);
}
