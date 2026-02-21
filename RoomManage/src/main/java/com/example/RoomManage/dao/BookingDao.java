package com.example.RoomManage.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class BookingDao {

    @Autowired JdbcTemplate jdbc;

    public int todayBookedRooms() {
        return jdbc.queryForObject("""
          SELECT COUNT(*) FROM booking
          WHERE booking_date = CURRENT_DATE
        """, Integer.class);
    }

    public int tomorrowBookedRooms() {
        return jdbc.queryForObject("""
          SELECT COUNT(*) FROM booking
          WHERE booking_date = CURRENT_DATE + 1
        """, Integer.class);
    }
}
