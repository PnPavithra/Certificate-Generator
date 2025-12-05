package com.example.OrderService.Model;


import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Data
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String productId;
    private int quantity;

    private String customerCity;
    private String customerState;

    private String allocatedWarehouse;
    private String status = "PENDING";
}
