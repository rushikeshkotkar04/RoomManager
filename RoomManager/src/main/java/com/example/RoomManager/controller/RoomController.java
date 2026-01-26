package com.example.RoomManager.controller;
import com.example.RoomManager.dto.CreateRoomRequest;
import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.repository.ApartmentRepository;
import com.example.RoomManager.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomRepository repo;
    private final ApartmentRepository apartmentRepo;


    @GetMapping("/{id}")
    public List<Room> getAll(@PathVariable Long id) {
//        return repo.findByApartmentId(id);
        return repo.findAll();
    }


    @PostMapping("/{apartmentId}")
    public Room create(@PathVariable Long apartmentId,
                       @RequestBody CreateRoomRequest r) {

        Apartment a = apartmentRepo.findById(apartmentId).orElseThrow();

        Room room = new Room();
        room.setRoomNumber(r.getRoomNumber());
        room.setBeds(r.getBeds());
        room.setApartment(a);

        return repo.save(room);
    }

}
