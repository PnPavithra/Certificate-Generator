package com.example.WarehouseService.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String city;
    private String state;
    private String status = "active";
}
