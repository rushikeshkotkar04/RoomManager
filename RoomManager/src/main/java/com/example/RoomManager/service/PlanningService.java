package com.example.RoomManager.service;


import com.example.RoomManager.constants.RoomStatus;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.Orders;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.RoomRepo;
import com.example.RoomManager.repository.StoreRoomRepo;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlanningService {

    private RoomRepo roomRepo;
    private StoreRoomRepo storeRoomRepo;
    @Async
    public void plan(StoreRoom storeRoom){
        List<Room> rooms = roomRepo.findAll();

        int totalRoomBedsheet=0;
        int totalRoomPillow=0;
        int totalRoomTowel=0;

        for (Room room:rooms){
            String roomStatus = room.getRoomStatus();
            int roomBed=room.getNoOfBed();
            totalRoomBedsheet+=roomBed;
            totalRoomPillow+=(roomBed*2);
            totalRoomTowel+=(roomBed*2);

        }
        Orders order=new Orders();
        boolean flag=false;
        if (totalRoomBedsheet>storeRoom.getNoOfBedsheet()){
            order.setNoOfBedsheet(totalRoomBedsheet-storeRoom.getNoOfBedsheet());
            flag=true;
        }
        if(totalRoomPillow>storeRoom.getNoOfPillowCover()){
            order.setNoOfPillowCover(totalRoomPillow-storeRoom.getNoOfPillowCover());
            flag=true;
        }
        if (totalRoomTowel>storeRoom.getNoOfTowel()){
            order.setNoOfTowel(totalRoomTowel-storeRoom.getNoOfTowel());
            flag=true;
        }

        if (flag){
            System.out.println(order);
            System.out.println("Order has been sent");
        }
        else{
            System.out.println("Nothing..............");
        }
    }
}
