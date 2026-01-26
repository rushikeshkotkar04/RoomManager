package com.example.RoomManager.dto;

import lombok.*;

import java.time.LocalDate;

@Getter @Setter
public class CreateBookingRequest {
    private Long roomId;
    private LocalDate startDate;
    private LocalDate endDate;
}
