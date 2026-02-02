package com.example.RoomManager.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Spare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int totalBed;
    private int totalPillow;
    private int totalTowel;

    private int availablePillow;
    private int availableBed;
    private int availableTowel;

    @OneToOne
    private StoreRoom storeRoom;


}
