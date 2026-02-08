package com.example.RoomManager.dto;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;


@Setter
@Getter
public class OrderDTO {
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    private int roomPackageId;
    private int noOfBedsheet;
    private int noOfTowel;
    private int noOfPillowCover;
}
