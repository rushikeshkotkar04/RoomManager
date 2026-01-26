package com.example.RoomManager.repository;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
    List<StockOrder> findByStatus(OrderStatus status);
}
