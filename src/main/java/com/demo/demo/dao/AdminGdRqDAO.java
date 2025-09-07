package com.demo.demo.dao;

import com.demo.demo.entity.GraduationRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class AdminGdRqDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<String> getTables(String pattern) {
        String sql = "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA='project' AND TABLE_NAME LIKE ?";
        return jdbcTemplate.queryForList(sql, new Object[]{pattern}, String.class);
    }

    public List<GraduationRequirement> getTableContents(String tableName) {
        String sql = "SELECT * FROM `" + tableName + "`";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            GraduationRequirement req = new GraduationRequirement();
            req.setGrId(rs.getString("GR_id"));
            req.setGrCode(rs.getString("GR_code"));
            req.setGrNeed(rs.getString("GR_need"));
            return req;
        });
    }

    public void updateRow(String tableName, Map<String, String> rowData) {
        StringBuilder sql = new StringBuilder("UPDATE `" + tableName + "` SET ");
        rowData.forEach((key, value) -> {
            if (!key.equals("GR_id")) {
                sql.append(key).append(" = '").append(value).append("', ");
            }
        });
        sql.setLength(sql.length() - 2); // Remove trailing comma and space
        sql.append(" WHERE GR_id = '").append(rowData.get("GR_id")).append("'");
        jdbcTemplate.update(sql.toString());
    }

    public void deleteRow(String tableName, Map<String, String> rowData) {
        String sql = "DELETE FROM `" + tableName + "` WHERE GR_id = ?";
        jdbcTemplate.update(sql, rowData.get("GR_id"));
    }
}
