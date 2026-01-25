package com.example.RoomManager.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class RoomItemRequirement {

    @Id @GeneratedValue
    private Long id;

    private Long itemId;
    private int quantityPerRoom;
}
