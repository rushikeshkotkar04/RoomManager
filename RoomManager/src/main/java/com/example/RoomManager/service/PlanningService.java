package com.example.RoomManager.service;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.InventoryStock;
import com.example.RoomManager.entity.OrderItem;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.InventoryRepository;
import com.example.RoomManager.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PlanningService {

    private final RequirementService requirementService;
    private final InventoryRepository inventoryRepo;
    private final OrderRepository orderRepo;
    private final OrderService orderService;

    @Async
    public void plan(StoreRoom store) {

        LocalDate targetDate = LocalDate.now().plusDays(1);

        Map<ProductType, Integer> required =
                requirementService.get(targetDate).getRequired();

        for (ProductType product : ProductType.values()) {

            int needed = required.getOrDefault(product, 0);

            InventoryStock stock =
                    inventoryRepo.findByStoreRoomIdAndProduct(store.getId(), product)
                            .orElseThrow();

            int available = stock.getAvailableQty();

            int incoming = orderRepo
                    .findByStoreRoomIdAndDeliveryDateAndStatus(
                            store.getId(), targetDate, OrderStatus.PLACED)
                    .stream()
                    .flatMap(o -> o.getItems().stream())
                    .filter(i -> i.getProduct() == product)
                    .mapToInt(OrderItem::getQuantity)
                    .sum();

            int total = available + incoming;

            if (total < needed) {
                int shortage = needed - total;
                orderService.placeOrder(store, product, shortage, targetDate);
                System.out.println("Order has been placed");
            }
        }
    }
}

