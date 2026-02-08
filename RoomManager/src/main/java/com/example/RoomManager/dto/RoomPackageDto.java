package com.example.RoomManager.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RoomPackageDto {
    private int id;
    private int roomId;
    private int storeId;
    private int noOfBed;
    private int pillowCover;
    private int towel;
    private int count;
    private boolean lowStock;
    private int needed; // how many more needed to reach requiredCount
}
