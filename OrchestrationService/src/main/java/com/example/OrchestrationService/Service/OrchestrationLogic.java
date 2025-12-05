package com.example.OrchestrationService.Service;

import com.example.OrchestrationService.Client.WarehouseClient;
import com.example.OrchestrationService.Dto.OrderRequest;
import com.example.OrchestrationService.Dto.StockResponse;
import com.example.OrchestrationService.Dto.WarehouseResponse;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class OrchestrationLogic {

    private final WarehouseClient warehouseClient;

    public OrchestrationLogic(WarehouseClient warehouseClient) {
        this.warehouseClient = warehouseClient;
    }

    public WarehouseResponse assignWarehouse(OrderRequest req) {

        // 1. Fetch all warehouses that have the product
        List<StockResponse> stocks = warehouseClient.getStock(req.getProductId());

        // 2. Pick warehouse with highest stock that meets requirement
        StockResponse best = stocks.stream()
                .filter(s -> s.getQuantity() >= req.getQuantity())
                .max(Comparator.comparing(StockResponse::getQuantity))
                .orElse(null);

        WarehouseResponse res = new WarehouseResponse();

        if (best == null) {
            res.setWarehouseName("NONE");
            res.setStatus("OUT_OF_STOCK");
            return res;
        }

        // 3. REDUCE STOCK — FIXED!
        warehouseClient.reduceStock(
                best.getWarehouse().getId(),
                req.getProductId(),
                req.getQuantity()
        );

        // 4. Return result
        res.setWarehouseName("Warehouse-" + best.getWarehouse().getId());
        res.setStatus("ALLOCATED");

        return res;
    }
}
