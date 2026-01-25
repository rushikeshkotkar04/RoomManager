package com.example.RoomManager.repository;

import com.example.RoomManager.entity.DailyStock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyStockRepository extends JpaRepository<DailyStock, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    select d from DailyStock d
    where d.buildingId = :b and d.itemId = :i and d.date = :dt
    """)
    Optional<DailyStock> lockStock(Long b, Long i, LocalDate dt);

    List<DailyStock> findByBuildingIdAndDate(Long buildingId, LocalDate date);
}
