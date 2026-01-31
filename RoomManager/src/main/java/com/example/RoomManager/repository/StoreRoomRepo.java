package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



@Repository
public interface StoreRoomRepo extends JpaRepository<StoreRoom, Integer> {

    @Query("SELECT s FROM StoreRoom s WHERE s.id = ?1")
    Room findByStoreId(int storeRoomId);

    @Query("SELECT s FROM StoreRoom s WHERE s.apartment.id = :apartmentId")
    StoreRoom findByApartmentId(int apartmentId);
}
