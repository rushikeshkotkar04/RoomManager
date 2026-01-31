package com.example.RoomManager.entity;


import com.example.RoomManager.constants.RoomStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int roomId;
    private int apartmentId;
    private LocalDate startDate;
    private LocalDate endDate;


}
