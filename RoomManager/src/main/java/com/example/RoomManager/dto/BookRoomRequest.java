package com.example.RoomManager.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookRoomRequest {
    public Long roomId;
    public Long buildingId;
    public LocalDate startDate;
    public LocalDate endDate;
}
