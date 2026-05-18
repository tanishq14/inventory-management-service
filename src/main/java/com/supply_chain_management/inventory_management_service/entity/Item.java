package com.supply_chain_management.inventory_management_service.entity;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private int quantity;
    private double cost;
}
