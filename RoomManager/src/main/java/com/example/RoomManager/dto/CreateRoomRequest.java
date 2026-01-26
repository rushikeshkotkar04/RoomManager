package com.example.RoomManager.dto;

import lombok.Data;

@Data
public class CreateRoomRequest {
    private String roomNumber;
    private int beds;
}

