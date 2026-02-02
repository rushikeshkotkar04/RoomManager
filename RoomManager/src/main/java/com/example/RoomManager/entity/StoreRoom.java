package com.example.RoomManager.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;



@Entity
@Getter
@Setter
public class StoreRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int noOfBedsheet;
    private int noOfPillowCover;
    private int noOfTowel;

    private int lockedBedsheet;
    private int lockedPillowCover;
    private int lockedTowel;

    @OneToOne(mappedBy = "storeRoom")
    @JsonBackReference
    private Apartment apartment;

    @OneToOne
    private Spare spare;


}
