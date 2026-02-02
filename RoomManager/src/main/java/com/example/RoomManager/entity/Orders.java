package com.example.RoomManager.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;


@Entity
@Getter
@Setter
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int noOfBedsheet;
    private int noOfPillowCover;
    private int noOfTowel;

    @OneToOne
    private Apartment apartment;

    private ZonedDateTime createdTimeDate;


    @Override
    public String toString() {
        return "Orders{" +
                "id=" + id +
                ", noOfBedsheet=" + noOfBedsheet +
                ", noOfPillowCover=" + noOfPillowCover +
                ", noOfTowel=" + noOfTowel +
                '}';
    }
}
