package com.example.OrderService.Controller;

import com.example.OrderService.Dto.OrderRequest;
import com.example.OrderService.Model.Order;
import com.example.OrderService.Service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // CREATE - create new order (with orchestration)
    @PostMapping("/create")
    public Order createOrder(@RequestBody OrderRequest req) {
        return orderService.createOrder(req);
    }

    // READ - single order by ID
    @GetMapping("/{id}")
    public Order getOrder(@PathVariable int id) {
        return orderService.getOrder(id);
    }

    // READ - all orders
    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // UPDATE - generic update (fields from request body)
    @PutMapping("/update/{id}")
    public Order updateOrder(@PathVariable int id, @RequestBody Order updated) {
        return orderService.updateOrder(id, updated);
    }

    // DELETE - order by ID
    @DeleteMapping("/delete/{id}")
    public String deleteOrder(@PathVariable int id) {
        orderService.deleteOrder(id);
        return "Order deleted successfully!";
    }
}
