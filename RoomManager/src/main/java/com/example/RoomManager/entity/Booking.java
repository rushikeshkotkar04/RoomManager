package com.example.RoomManager.entity;

import com.example.RoomManager.constants.BookingStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter
public class Booking {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Room room;

    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;
}
