package com.example.RoomManager.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomPackageCreateRequest {

    private int roomId;
    private int noOfBed;
    private int pillowCover;
    private int towel;
    private Integer storeRoomId;


    @Override
    public String toString() {
        return "RoomPackageCreateRequest{" +
                "roomId=" + roomId +
                ", noOfBed=" + noOfBed +
                ", pillowCover=" + pillowCover +
                ", towel=" + towel +
                ", storeRoomId=" + storeRoomId +
                '}';
    }
}
