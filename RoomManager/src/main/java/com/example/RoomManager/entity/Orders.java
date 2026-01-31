package com.example.RoomManager.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;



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
