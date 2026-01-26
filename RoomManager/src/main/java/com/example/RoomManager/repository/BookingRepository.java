package com.example.RoomManager.repository;

import com.example.RoomManager.constants.BookingStatus;
import com.example.RoomManager.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long>{
    List<Booking> findByStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            List<BookingStatus> st, LocalDate d1, LocalDate d2);
}