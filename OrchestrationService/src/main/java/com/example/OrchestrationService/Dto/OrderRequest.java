package com.example.OrchestrationService.Dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String productId;
    private int quantity;
    private String customerCity;
    private String customerState;
}
