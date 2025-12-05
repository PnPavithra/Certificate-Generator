package com.example.OrchestrationService.Dto;

import lombok.Data;

@Data
public class StockResponse {
    private int id;
    private String productId;
    private int quantity;

    // warehouse is an object (NOT an int)
    private WarehouseDto warehouse;
}
