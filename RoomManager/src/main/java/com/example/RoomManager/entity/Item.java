package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Item {
    @Id @GeneratedValue
    private Long id;
    private String name; // BEDSHEET, PILLOW_COVER
}
