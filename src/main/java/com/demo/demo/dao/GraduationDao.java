package com.demo.demo.dao;

import com.demo.demo.entity.Graduation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class GraduationDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int checkCourses(String studentId) {
        String sql = "SELECT COUNT(*) AS count FROM Report WHERE S_id = ? AND R_code IN ('YHD1002', 'YHD1001')";
        return jdbcTemplate.queryForObject(sql, new Object[]{studentId}, Integer.class);
    }

    public int checkSubstituteCourses(String studentId) {
        String sql = "SELECT COUNT(DISTINCT R_code) AS count FROM Report JOIN `Substitute-2021` ON Report.R_code = `Substitute-2021`.SS_code WHERE S_id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{studentId}, Integer.class);
    }

    public void updateLanguageCertification(String studentId) {
        String sql = "UPDATE Student SET S_EN = 1 WHERE S_id = ?";
        jdbcTemplate.update(sql, studentId);
    }

    public int insertGraduation(String studentId) {
        String sql = "INSERT INTO Graduation (S_id, G_LB, G_LB_S, G_CL, G_CL_S, G_ME, G_ME_S, G_1major ,G_1major_S, G_2major, G_2major_S, G_total, G_total_S, G_option1, G_option1_S, G_option2, G_option2_S, G_option3, G_option3_S, G_option4, G_option4_S, G_option5, G_option5_S) VALUES (?, 0, 22, 0 , 20 , 0 , 21 , 0, 36, 0, 36, 0, 135, 0, 15, 0, 15, 0, 15, 0, 15, 0, 15)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, studentId);
            return ps;
        }, keyHolder);
        return keyHolder.getKey().intValue();
    }

    public void updateGraduationField(int generatedGId, String field, String subquery) {
        String sql = "UPDATE Graduation SET " + field + " = " + field + " + (" + subquery + ") WHERE G_id = ?";
        jdbcTemplate.update(sql, generatedGId);
    }

    public void insertHistory(String studentId, int generatedGId) {
        String sql = "INSERT INTO History (S_id, G_id, H_date) VALUES (?, ?, NOW())";
        jdbcTemplate.update(sql, studentId, generatedGId);
    }

    public List<Graduation> findBySId(String sId) {
        String sql = "SELECT * FROM Graduation WHERE S_id = ?";
        return jdbcTemplate.query(sql, new Object[]{sId}, new BeanPropertyRowMapper<>(Graduation.class));
    }
}
