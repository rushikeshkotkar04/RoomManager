package com.example.RoomManager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Building {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
}
