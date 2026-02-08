package com.example.RoomManager.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Getter
@Setter
public class RoomPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int roonId;
    private int noOfBed;
    private int pillowCover;
    private int towel;

    @ManyToOne
    private StoreRoom storeRoom;

    private int count = 2; // default value, DB updated when booking

    @Override
    public String toString() {
        return "RoomPackage{" +
                "id=" + id +
                ", roonId=" + roonId +
                ", noOfBed=" + noOfBed +
                ", pillowCover=" + pillowCover +
                ", towel=" + towel +
                ", storeRoom=" + storeRoom +
                ", count=" + count +
                '}';
    }
}

