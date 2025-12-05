package com.example.WarehouseService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.WarehouseService.Model.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Integer> {
}
