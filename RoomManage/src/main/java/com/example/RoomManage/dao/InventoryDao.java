package com.example.RoomManage.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public class InventoryDao {

    @Autowired
    JdbcTemplate jdbc;

    public BigDecimal getAvailableStock(String productId) {
        return jdbc.queryForObject("""
            SELECT COALESCE(SUM(stockqty),0)
            FROM storage_stock
            WHERE product_id = ?
        """, BigDecimal.class, productId);
    }

    public void deductStock(String productId, BigDecimal qty) {
        jdbc.update("""
            UPDATE storage_stock
            SET stockqty = stockqty - ?
            WHERE product_id = ?
        """, qty, productId);
    }
}
