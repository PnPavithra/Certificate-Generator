package com.example.OrderService.Service;

import com.example.OrderService.Client.OrchestrationClient;
import com.example.OrderService.Dto.OrderRequest;
import com.example.OrderService.Dto.WarehouseResponse;
import com.example.OrderService.Model.Order;
import com.example.OrderService.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrchestrationClient orchestrationClient;

    public OrderService(OrderRepository orderRepo, OrchestrationClient orchestrationClient) {
        this.orderRepo = orderRepo;
        this.orchestrationClient = orchestrationClient;
    }

    // CREATE
    public Order createOrder(OrderRequest req) {

        // Step 1: Save order as pending
        Order order = new Order();
        order.setProductId(req.getProductId());
        order.setQuantity(req.getQuantity());
        order.setCustomerCity(req.getCustomerCity());
        order.setCustomerState(req.getCustomerState());
        order.setStatus("PENDING");

        order = orderRepo.save(order);

        // Step 2: Call Orchestration service via API Gateway
        WarehouseResponse res = orchestrationClient.assignWarehouse(req);

        // Step 3: Update order with warehouse + status
        order.setAllocatedWarehouse(res.getWarehouseName());
        order.setStatus(res.getStatus());

        return orderRepo.save(order);
    }

    // READ (single)
    public Order getOrder(int id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    // READ (all)
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // UPDATE
    public Order updateOrder(int id, Order updated) {

        Order existing = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        // Decide what can be updated. Here we allow full update.
        existing.setProductId(updated.getProductId());
        existing.setQuantity(updated.getQuantity());
        existing.setCustomerCity(updated.getCustomerCity());
        existing.setCustomerState(updated.getCustomerState());
        existing.setAllocatedWarehouse(updated.getAllocatedWarehouse());
        existing.setStatus(updated.getStatus());

        return orderRepo.save(existing);
    }

    // DELETE
    public void deleteOrder(int id) {
        if (!orderRepo.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepo.deleteById(id);
    }
}
