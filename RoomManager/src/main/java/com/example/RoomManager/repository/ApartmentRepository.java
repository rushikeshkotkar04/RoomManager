package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApartmentRepository extends JpaRepository<Apartment,Long>{}
