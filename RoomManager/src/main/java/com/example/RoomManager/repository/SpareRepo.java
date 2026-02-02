package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.Spare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SpareRepo extends JpaRepository<Spare, Integer> {

}
