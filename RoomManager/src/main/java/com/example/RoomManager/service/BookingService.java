package com.example.RoomManager.service;


import com.example.RoomManager.constants.RoomStatus;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.ApartmentRepo;
import com.example.RoomManager.repository.RoomRepo;
import com.example.RoomManager.repository.StoreRoomRepo;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
@RequiredArgsConstructor
public class BookingService {

    @Autowired
    private ApartmentRepo apartmentRepo;
    @Autowired
    private RoomRepo roomRepo;
    @Autowired
    private StoreRoomRepo storeRoomRepo;
    @Autowired
    private PlanningService planningService;

    public String bookRoom(Booking booking){
        int roomId=booking.getRoomId();
        int apartmentId=booking.getApartmentId();

        Room room=roomRepo.findByRoomId(roomId);
        StoreRoom storeRoom=storeRoomRepo.findByApartmentId(apartmentId);

        if (room.getRoomStatus().equalsIgnoreCase(RoomStatus.BOOKED.toString())){
            return "Room is already booked";
        }

        int bed=room.getNoOfBed();
        int reqBedsheet=storeRoom.getNoOfBedsheet();
        int reqPillow=storeRoom.getNoOfPillowCover();
        int reqTowel=storeRoom.getNoOfTowel();
        if(reqBedsheet<bed || reqPillow<bed*2 || reqBedsheet<bed*2){
            return "Inventory is not sufficient";
        }

        room.setRoomStatus(RoomStatus.BOOKED.toString());
        room.setStartDate(booking.getStartDate());
        room.setEndDate(booking.getEndDate());
        storeRoom.setLockedBedsheet(storeRoom.getLockedBedsheet()+reqBedsheet);
        storeRoom.setLockedPillowCover(storeRoom.getNoOfPillowCover()+reqPillow);
        storeRoom.setLockedTowel(storeRoom.getNoOfTowel()+reqTowel);

        roomRepo.save(room);
        storeRoomRepo.save(storeRoom);
        planningService.plan(storeRoom);
        return "Room with room ID "+roomId+" is booked";

    }

    public String checkIn(Booking booking){
        int roomId=booking.getRoomId();
        int apartmentId=booking.getApartmentId();
        Room room=roomRepo.findByRoomId(roomId);
        StoreRoom storeRoom=storeRoomRepo.findByApartmentId(apartmentId);
        room.setRoomStatus(RoomStatus.CHECK_IN.toString());
        return "User checked in";
    }

    public String checkOut(Booking booking){
        int roomId=booking.getRoomId();
        int apartmentId=booking.getApartmentId();
        Room room=roomRepo.findByRoomId(roomId);
        StoreRoom storeRoom=storeRoomRepo.findByApartmentId(apartmentId);
        room.setRoomStatus(RoomStatus.CHECK_OUT.toString());
        int bed=room.getNoOfBed();
        int reqBedsheet=storeRoom.getNoOfBedsheet();
        int reqPillow=storeRoom.getNoOfPillowCover();
        int reqTowel=storeRoom.getNoOfTowel();
        storeRoom.setLockedTowel(storeRoom.getNoOfTowel()-reqPillow);
        storeRoom.setLockedBedsheet(storeRoom.getLockedBedsheet()-reqBedsheet);
        storeRoom.setLockedPillowCover(storeRoom.getLockedPillowCover()-reqPillow);
        return "User checked Out";
    }

    public String cancel(Booking booking){
        int roomId=booking.getRoomId();
        int apartmentId=booking.getApartmentId();
        Room room=roomRepo.findByRoomId(roomId);
        StoreRoom storeRoom=storeRoomRepo.findByApartmentId(apartmentId);
        room.setRoomStatus(RoomStatus.CHECK_OUT.toString());
        int bed=room.getNoOfBed();
        int reqBedsheet=storeRoom.getNoOfBedsheet();
        int reqPillow=storeRoom.getNoOfPillowCover();
        int reqTowel=storeRoom.getNoOfTowel();
        storeRoom.setLockedTowel(storeRoom.getLockedTowel()-reqPillow);
        storeRoom.setLockedBedsheet(storeRoom.getLockedBedsheet()-reqBedsheet);
        storeRoom.setLockedPillowCover(storeRoom.getLockedPillowCover()-reqPillow);

        storeRoom.setNoOfBedsheet(storeRoom.getNoOfBedsheet()+reqBedsheet);
        storeRoom.setNoOfTowel(storeRoom.getNoOfTowel()+reqTowel);
        storeRoom.setNoOfPillowCover(storeRoom.getNoOfPillowCover()+reqPillow);
        return "Booking cancelled";
    }
}
