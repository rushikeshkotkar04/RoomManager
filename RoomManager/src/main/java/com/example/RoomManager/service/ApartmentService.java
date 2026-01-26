package com.example.RoomManager.service;

import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.ApartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApartmentService {

    private final ApartmentRepository repo;

    public Apartment create(String name) {
        Apartment a = new Apartment();
        a.setName(name);
        StoreRoom s = new StoreRoom();
        s.setApartment(a);
        a.setStoreRoom(s);
        return repo.save(a);
    }

    public Apartment get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<Apartment> getAll(){
        return repo.findAll();
    }
}
