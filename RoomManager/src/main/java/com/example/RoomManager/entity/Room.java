package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Room {
    @Id @GeneratedValue
    private Long id;
    private String roomNumber;
    private Long buildingId;
}
