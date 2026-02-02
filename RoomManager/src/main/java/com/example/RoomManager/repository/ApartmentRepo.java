package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.StoreRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



@Repository
public interface ApartmentRepo extends JpaRepository<Apartment, Integer> {

}
