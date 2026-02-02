package com.example.RoomManager.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String apartmentName;

    @OneToMany(mappedBy = "apartment",cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Room> rooms;

    @OneToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    private StoreRoom storeRoom;

    @OneToOne(mappedBy = "orders",cascade = CascadeType.ALL)
    private Orders orders;

}
