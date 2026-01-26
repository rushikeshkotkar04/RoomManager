package com.example.RoomManager.entity;

import com.example.RoomManager.constants.ProductType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
public class OrderItem {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Order order;

    @Enumerated(EnumType.STRING)
    private ProductType product;

    private int quantity;
}
