package com.demo.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@Repository
public class ViewHistoryDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> getHistoriesByUserId(String userId) {
        String sql = "SELECT H_date, G_id FROM History WHERE S_id = ? ORDER BY H_date DESC";
        return jdbcTemplate.queryForList(sql, new Object[]{userId});
    }
}
