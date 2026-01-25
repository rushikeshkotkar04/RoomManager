package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"buildingId", "itemId"})
})
public class Stock {

    @Id @GeneratedValue
    private Long id;

    private Long buildingId;
    private Long itemId;
    private int totalQuantity;
}
