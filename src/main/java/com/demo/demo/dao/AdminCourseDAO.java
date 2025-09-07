package com.demo.demo.dao;

import com.demo.demo.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

@Repository
public class AdminCourseDAO {

    private final DataSource dataSource;

    @Autowired
    public AdminCourseDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<String> getTables(String pattern) {
        List<String> tables = new ArrayList<>();
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            try (ResultSet rs = metaData.getTables(null, null, pattern, new String[]{"TABLE"})) {
                while (rs.next()) {
                    tables.add(rs.getString(3));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tables;
    }

    public List<Course> getTableContents(String tableName) {
        List<Course> courses = new ArrayList<>();
        String query = "SELECT * FROM `" + tableName + "`";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Course course = new Course();
                course.setC_type(rs.getString("C_type"));
                course.setC_code(rs.getString("C_code"));
                course.setC_name(rs.getString("C_name"));
                course.setC_credits(rs.getInt("C_credits"));
                courses.add(course);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    public List<Course> searchCourses(String tableName, String name, String code, String type, String credits) {
        List<Course> courses = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM `" + tableName + "` WHERE 1=1");
        if (name != null && !name.isEmpty()) {
            query.append(" AND C_name LIKE ?");
        }
        if (code != null && !code.isEmpty()) {
            query.append(" AND C_code LIKE ?");
        }
        if (type != null && !type.isEmpty()) {
            query.append(" AND C_type = ?");
        }
        if (credits != null && !credits.isEmpty()) {
            query.append(" AND C_credits = ?");
        }

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            int paramIndex = 1;
            if (name != null && !name.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + name + "%");
            }
            if (code != null && !code.isEmpty()) {
                pstmt.setString(paramIndex++, "%" + code + "%");
            }
            if (type != null && !type.isEmpty()) {
                pstmt.setString(paramIndex++, type);
            }
            if (credits != null && !credits.isEmpty()) {
                pstmt.setInt(paramIndex, Integer.parseInt(credits));
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Course course = new Course();
                    course.setC_type(rs.getString("C_type"));
                    course.setC_code(rs.getString("C_code"));
                    course.setC_name(rs.getString("C_name"));
                    course.setC_credits(rs.getInt("C_credits"));
                    courses.add(course);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    public void updateRow(String tableName, Map<String, String> rowData) {
        StringBuilder query = new StringBuilder("UPDATE `" + tableName + "` SET ");
        for (String key : rowData.keySet()) {
            if (!"C_code".equals(key)) {
                query.append(key).append(" = ?, ");
            }
        }
        query.setLength(query.length() - 2); // 마지막 쉼표와 공백 제거
        query.append(" WHERE C_code = ?");

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query.toString())) {
            int paramIndex = 1;
            for (String key : rowData.keySet()) {
                if (!"C_code".equals(key)) {
                    pstmt.setString(paramIndex++, rowData.get(key));
                }
            }
            pstmt.setString(paramIndex, rowData.get("C_code"));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRow(String tableName, Map<String, String> rowData) {
        String query = "DELETE FROM `" + tableName + "` WHERE C_code = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, rowData.get("C_code"));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
