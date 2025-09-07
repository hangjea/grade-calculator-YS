package com.demo.demo.dao;

import com.demo.demo.entity.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UploadDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void saveReports(List<Report> reports) {
        String sql = "INSERT INTO Report (S_ID, R_semester, R_type, R_code, R_name, R_credits, R_score) VALUES (?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                Report report = reports.get(i);
                ps.setInt(1, report.getSId());
                ps.setString(2, report.getRSemester());
                ps.setString(3, report.getRType());
                ps.setString(4, report.getRCode());
                ps.setString(5, report.getRName());
                ps.setFloat(6, report.getRCredits());
                ps.setString(7, report.getRScore());
            }

            @Override
            public int getBatchSize() {
                return reports.size();
            }
        });
    }
}
