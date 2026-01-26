package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

@Entity
@Getter @Setter
public class Room {
    @Id @GeneratedValue
    private Long id;
    private String roomNumber;
    private int beds;

    @ManyToOne
    private Apartment apartment;
}
