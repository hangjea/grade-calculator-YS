package com.demo.demo.dao;

import com.demo.demo.entity.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ReportDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Report> findBySId(String studentId) {
        String sql = "SELECT R_semester, R_code, R_name, R_type, R_score FROM Report WHERE S_id = ?";
        return jdbcTemplate.query(sql, new Object[]{studentId}, this::mapRowToReport);
    }

    private Report mapRowToReport(ResultSet rs, int rowNum) throws SQLException {
        Report report = new Report();
        report.setRSemester(rs.getString("R_semester"));
        report.setRCode(rs.getString("R_code"));
        report.setRName(rs.getString("R_name"));
        report.setRType(rs.getString("R_type"));
        report.setRScore(rs.getString("R_score"));
        return report;
    }
}
