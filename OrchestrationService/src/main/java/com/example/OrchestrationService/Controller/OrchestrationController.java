package com.example.OrchestrationService.Controller;

import com.example.OrchestrationService.Dto.OrderRequest;
import com.example.OrchestrationService.Dto.WarehouseResponse;
import com.example.OrchestrationService.Service.OrchestrationLogic;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orchestration")
public class OrchestrationController {

    private final OrchestrationLogic orchestrationLogic;

    public OrchestrationController(OrchestrationLogic orchestrationLogic) {
        this.orchestrationLogic = orchestrationLogic;
    }

    @PostMapping("/assign")
    public WarehouseResponse assignWarehouse(@RequestBody OrderRequest req) {
        return orchestrationLogic.assignWarehouse(req);
    }
}
