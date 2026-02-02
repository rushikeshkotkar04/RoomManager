package com.example.RoomManager.service;


import com.example.RoomManager.constants.RoomStatus;
import com.example.RoomManager.entity.*;
import com.example.RoomManager.repository.OrderRepo;
import com.example.RoomManager.repository.RoomRepo;
import com.example.RoomManager.repository.SpareRepo;
import com.example.RoomManager.repository.StoreRoomRepo;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@AllArgsConstructor
public class PlanningService {

    private RoomRepo roomRepo;
    private StoreRoomRepo storeRoomRepo;
    private OrderRepo orderRepo;
    private SpareRepo spareRepo;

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

    public void planForRooms(Booking booking){
        Room room=this.roomRepo.getReferenceById(booking.getRoomId());
        Apartment apartment= this.roomRepo.findByRoomId(booking.getRoomId()).getApartment();
        Spare spare=this.storeRoomRepo.getReferenceById(apartment.getStoreRoom().getId()).getSpare();
        StoreRoom storeRoom=apartment.getStoreRoom();
        LocalDate startDate = booking.getStartDate();
        LocalDate endDate = booking.getEndDate();
        int daysBetween = Math.toIntExact(ChronoUnit.DAYS.between(startDate, endDate));

        int reqBedsheets=room.getNoOfBed()*daysBetween;
        int reqPillowCovers=room.getPillowCover()*daysBetween;
        int reqTowels=room.getTowel()*daysBetween;
        if (storeRoom.getNoOfBedsheet()>reqBedsheets){
            storeRoom.setLockedBedsheet(storeRoom.getNoOfBedsheet()+reqBedsheets);
            storeRoom.setNoOfBedsheet(storeRoom.getNoOfBedsheet()-reqBedsheets);
            reqBedsheets=0;
        }
        else {
            storeRoom.setLockedBedsheet(storeRoom.getNoOfBedsheet()+storeRoom.getNoOfBedsheet());
            reqBedsheets-=storeRoom.getNoOfBedsheet();
            storeRoom.setNoOfBedsheet(0);
        }
        if (storeRoom.getNoOfPillowCover()>reqPillowCovers){
            storeRoom.setLockedPillowCover(storeRoom.getNoOfPillowCover()+reqPillowCovers);
            storeRoom.setNoOfPillowCover(storeRoom.getNoOfPillowCover()-reqPillowCovers);
            reqPillowCovers=0;
        }
        else {
            storeRoom.setLockedPillowCover(storeRoom.getNoOfPillowCover()+storeRoom.getNoOfPillowCover());
            reqBedsheets-=storeRoom.getNoOfPillowCover();
            storeRoom.setNoOfPillowCover(0);
        }

        if (storeRoom.getNoOfTowel()>reqTowels){
            storeRoom.setLockedTowel(storeRoom.getNoOfTowel()+reqTowels);
            storeRoom.setNoOfTowel(storeRoom.getNoOfTowel()-reqTowels);
            reqTowels=0;
        }
        else {
            storeRoom.setLockedTowel(storeRoom.getNoOfTowel()+storeRoom.getNoOfTowel());
            reqBedsheets-=storeRoom.getNoOfTowel();
            storeRoom.setNoOfTowel(0);
        }
        storeRoomRepo.save(storeRoom);

        if (spare.getAvailableBed()<spare.getTotalBed()){
            reqBedsheets+=(spare.getTotalBed()-spare.getAvailableBed());
        }
        if (spare.getAvailablePillow()<spare.getTotalPillow()){
            reqPillowCovers+=(spare.getTotalPillow()-spare.getAvailablePillow());
        }
        if (spare.getAvailableTowel()<spare.getTotalTowel()){
            reqTowels+=(spare.getTotalTowel()-spare.getAvailableTowel());
        }

        boolean isOrderCreated=false;
        Orders order=new Orders();
        if (reqBedsheets>0){
            isOrderCreated=true;
            order.setNoOfBedsheet(reqBedsheets);
        }
         if (reqPillowCovers>0){
             isOrderCreated=true;
            order.setNoOfBedsheet(reqPillowCovers);
        }
         if (reqTowels>0){
             isOrderCreated=true;
            order.setNoOfBedsheet(reqTowels);
        }
         if (isOrderCreated){
             orderRepo.save(order);
             System.out.println("Order has been sent");
         }
         else{
             System.out.println("Nothing to order");
         }

    }


    public void orderReceivePlanning(Orders order){}

}
