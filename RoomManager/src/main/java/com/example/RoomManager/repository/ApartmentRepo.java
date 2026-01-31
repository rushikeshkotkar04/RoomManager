package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface ApartmentRepo extends JpaRepository<Apartment, Integer> {
}
