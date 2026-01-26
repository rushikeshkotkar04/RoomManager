package com.example.RoomManager.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

@Entity
@Getter @Setter
public class Apartment {
    @Id @GeneratedValue
    private Long id;
    private String name;

    @OneToOne(mappedBy = "apartment", cascade = CascadeType.ALL)
    @JsonBackReference
    private StoreRoom storeRoom;
}
