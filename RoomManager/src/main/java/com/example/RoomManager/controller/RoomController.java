package com.example.RoomManager.controller;

import com.example.RoomManager.entity.Room;
import com.example.RoomManager.repository.RoomRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/room")
@RequiredArgsConstructor
public class RoomController {

    @Autowired
    private RoomRepo roomRepo;

    @GetMapping
    public List<Room> getAllRoom(){
        return roomRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<String> addRoom(@RequestBody List<Room> rooms){
        roomRepo.saveAll(rooms);
        return ResponseEntity.ok("Saved");
    }
}
