package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.StoreRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StoreRoomRepository extends JpaRepository<StoreRoom,Long>{
    Optional<StoreRoom> findByApartmentId(Long id);
}
