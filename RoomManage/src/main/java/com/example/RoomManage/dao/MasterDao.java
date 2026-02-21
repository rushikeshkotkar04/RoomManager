package com.example.RoomManage.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class MasterDao {

    @Autowired
    JdbcTemplate jdbc;

    public List<Map<String,Object>> list(String table) {
        return jdbc.queryForList(
                "SELECT * FROM " + table);
    }

    public void insert(String table,
                       Map<String,Object> data) {

        String cols = String.join(",", data.keySet());
        String vals = data.keySet().stream()
                .map(k -> "?")
                .collect(Collectors.joining(","));

        jdbc.update(
                "INSERT INTO "+table+"("+cols+") VALUES("+vals+")",
                data.values().toArray()
        );
    }
}
