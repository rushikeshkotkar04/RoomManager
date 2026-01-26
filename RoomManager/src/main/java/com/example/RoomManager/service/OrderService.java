package com.example.RoomManager.service;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.*;
import com.example.RoomManager.repository.InventoryRepository;
import com.example.RoomManager.repository.OrderItemRepository;
import com.example.RoomManager.repository.OrderRepository;
import com.example.RoomManager.repository.StockOrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderItemRepository itemRepo;
    private final InventoryRepository inventoryRepo;

    @Transactional
    public Order placeOrder(StoreRoom store,
                            ProductType product,
                            int qty,
                            LocalDate deliveryDate) {

        Order order = new Order();
        order.setStoreRoom(store);
        order.setDeliveryDate(deliveryDate);
        order.setStatus(OrderStatus.PLACED);

        order = orderRepo.save(order);

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(qty);

        itemRepo.save(item);
        order.getItems().add(item);

        return order;
    }

    @Transactional
    public Order receive(Long orderId) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.RECEIVED)
            return order;

        for (OrderItem item : order.getItems()) {

            InventoryStock stock =
                    inventoryRepo.findByStoreRoomIdAndProduct(
                            order.getStoreRoom().getId(),
                            item.getProduct()
                    ).orElseThrow();

            stock.setAvailableQty(stock.getAvailableQty() + item.getQuantity());
        }

        order.setStatus(OrderStatus.RECEIVED);
        return orderRepo.save(order);
    }
}
