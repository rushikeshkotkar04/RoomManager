package com.example.RoomManager.repository;

import com.example.RoomManager.entity.RoomPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomPackageRepository extends JpaRepository<RoomPackage, Integer> {

    // find packages with count less than required count
    @Query("SELECT rp FROM RoomPackage rp WHERE rp.count < :requiredCount")
    List<RoomPackage> findLowStockPackages(@Param("requiredCount") int requiredCount);

    @Query("SELECT rp FROM RoomPackage rp " +
            "WHERE rp.roonId = :roomId " +
            "AND rp.storeRoom.id = :storeId")
    RoomPackage findByRoomIdAndStoreId(
            @Param("roomId") int roomId,
            @Param("storeId") int storeId
    );
}
