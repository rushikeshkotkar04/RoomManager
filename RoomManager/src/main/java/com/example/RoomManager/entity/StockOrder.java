package com.example.RoomManager.entity;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.constants.ProductType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Getter @Setter
public class StockOrder {

    @Id @GeneratedValue
    private Long id;

    private LocalDate forDate;

    @Enumerated(EnumType.STRING)
    private ProductType product;

    private int quantity;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne
    private Apartment apartment;
}
