package com.demo.demo.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminCourseUploadDAO {

    private final JdbcTemplate jdbcTemplate;

    public AdminCourseUploadDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createTable(String tableName, List<String> columns) {
        String columnDefinitions = String.join(" VARCHAR(255), ", columns) + " VARCHAR(255)";
        String sql = String.format("CREATE TABLE IF NOT EXISTS %s (%s)", tableName, columnDefinitions);
        jdbcTemplate.execute(sql);
    }

    public void saveCourses(String tableName, List<String> columns, List<List<String>> rowsData) {
        String columnNames = String.join(", ", columns);
        String questionMarks = String.join(", ", columns.stream().map(col -> "?").toArray(String[]::new));
        String sql = String.format("INSERT INTO %s (%s) VALUES (%s)", tableName, columnNames, questionMarks);

        for (List<String> rowData : rowsData) {
            jdbcTemplate.update(sql, rowData.toArray());
        }
    }
}
