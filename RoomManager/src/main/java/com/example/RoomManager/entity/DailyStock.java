package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"buildingId", "itemId", "date"})
})
public class DailyStock {

    @Id @GeneratedValue
    private Long id;

    private Long buildingId;
    private Long itemId;
    private LocalDate date;

    private int reservedQuantity;

    @Version
    private Long version;
}
