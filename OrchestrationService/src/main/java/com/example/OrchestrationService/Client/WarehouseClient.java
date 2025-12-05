package com.example.OrchestrationService.Client;

import com.example.OrchestrationService.Dto.StockResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "API-GATEWAY")
public interface WarehouseClient {

    @GetMapping("/warehouse/availability/{productId}")
    List<StockResponse> getStock(@PathVariable String productId);

    @PutMapping("/warehouse/reduceStock")
    String reduceStock(@RequestParam int warehouseId,
                       @RequestParam String productId,
                       @RequestParam int quantity);
}
