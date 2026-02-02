package com.example.RoomManager.entity;

import com.example.RoomManager.constants.RoomStatus;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;


@Entity
@Getter
@Setter
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int noOfBed;
    private int pillowCover;
    private int towel;
    private String roomStatus;

    @ManyToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    private Apartment apartment;

    private LocalDate startDate;
    private LocalDate endDate;


}
