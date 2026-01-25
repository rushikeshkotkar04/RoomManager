package com.example.RoomManager.repository;

import com.example.RoomManager.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock> findByBuildingIdAndItemId(Long buildingId, Long itemId);
}
