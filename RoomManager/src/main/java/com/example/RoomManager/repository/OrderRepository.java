package com.example.RoomManager.repository;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.entity.Order;
import com.example.RoomManager.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStoreRoomIdAndDeliveryDateAndStatus(
            Long storeId, LocalDate date, OrderStatus status);
}

