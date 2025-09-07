package com.demo.demo.dao;

import com.demo.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Student student) {
        String sql = "INSERT INTO Student (S_id, S_password, S_name, S_major2, S_major1, S_majorStatus, S_EN, S_IF, S_upload) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE S_password = VALUES(S_password), S_name = VALUES(S_name), S_major2 = VALUES(S_major2), " +
                "S_major1 = VALUES(S_major1), S_majorStatus = VALUES(S_majorStatus), S_EN = VALUES(S_EN), S_IF = VALUES(S_IF), S_upload = VALUES(S_upload)";
        return jdbcTemplate.update(sql, student.getSId(), student.getSPassword(), student.getSName(), student.getSMajor2(),
                student.getSMajor1(), student.getSMajorStatus(), student.getSEn(), student.getSIf(), student.getSUpload());
    } //이름 추가

    public Student findBySIdAndSPassword(String sId, String sPassword) {
        String sql = "SELECT * FROM Student WHERE S_id = ? AND S_password = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{sId, sPassword}, new BeanPropertyRowMapper<>(Student.class));
    }

    public Student findBySId(String sId) {
        String sql = "SELECT * FROM Student WHERE S_id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{sId}, new BeanPropertyRowMapper<>(Student.class));
    }

    public void deleteById(String userId) {
        String sql = "DELETE FROM Student WHERE S_id = ?";
        jdbcTemplate.update(sql, userId);
    }

    public int updatePassword(String sId, String newPassword) {
        String sql = "UPDATE Student SET S_password = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, newPassword, sId);
    }


    public int updateSName(String sId, String sName) {
        String sql = "UPDATE Student SET S_name = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sName, sId);
    }

    public int updateSMajor1(String sId, String sMajor1) {
        String sql = "UPDATE Student SET S_major1 = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sMajor1, sId);
    }

    public int updateSMajor2(String sId, String sMajor2) {
        String sql = "UPDATE Student SET S_major2 = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sMajor2, sId);
    }

    public int updateSMajorStatus(String sId, Integer sMajorStatus) {
        String sql = "UPDATE Student SET S_majorStatus = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sMajorStatus, sId);
    }

    public int updateSEn(String sId, Boolean sEn) {
        String sql = "UPDATE Student SET S_EN = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sEn, sId);
    }

    public int updateSIf(String sId, Boolean sIf) {
        String sql = "UPDATE Student SET S_IF = ? WHERE S_id = ?";
        return jdbcTemplate.update(sql, sIf, sId);
    }
}
