package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room,Long>{
    List<Room> findByApartmentId(Long id);

    List<Room> findAll();
}
