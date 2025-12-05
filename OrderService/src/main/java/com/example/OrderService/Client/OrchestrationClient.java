package com.example.OrderService.Client;

import com.example.OrderService.Dto.OrderRequest;
import com.example.OrderService.Dto.WarehouseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "API-GATEWAY")
public interface OrchestrationClient {

    @PostMapping("/orchestration/assign")
    WarehouseResponse assignWarehouse(@RequestBody OrderRequest request);
}
