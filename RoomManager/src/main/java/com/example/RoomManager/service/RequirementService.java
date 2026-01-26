package com.example.RoomManager.service;

import com.example.RoomManager.constants.BookingStatus;
import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.dto.RequirementResponse;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RequirementService {

    private final BookingRepository bookingRepo;

    public RequirementResponse get(LocalDate date) {

        List<Booking> bookings =
                bookingRepo.findByStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        List.of(BookingStatus.BOOKED, BookingStatus.CHECKED_IN), date, date);

        Map<ProductType,Integer> map = new EnumMap<>(ProductType.class);

        for (Booking b : bookings) {
            int beds = b.getRoom().getBeds();
            map.merge(ProductType.BEDSHEET, beds, Integer::sum);
            map.merge(ProductType.PILLOW_COVER, beds*2, Integer::sum);
            map.merge(ProductType.TOWEL, beds, Integer::sum);
        }

        return new RequirementResponse(date, map);
    }
}
