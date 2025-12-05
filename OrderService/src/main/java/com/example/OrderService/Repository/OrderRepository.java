package com.example.OrderService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.OrderService.Model.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
