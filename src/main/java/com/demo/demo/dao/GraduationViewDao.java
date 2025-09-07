package com.demo.demo.dao;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public class GraduationViewDao {

    public Map<String, Integer[]> getGraduationData(String studentId) throws SQLException {
        Map<String, Integer[]> data = new HashMap<>();

        String url = "jdbc:mysql://35.239.129.55:3306/project";
        String dbuser = "root";
        String dbpassword = "$qe;2s+]y=_=up\\~";

        String query = "SELECT G_LB, G_LB_S, G_CL, G_CL_S, G_ME, G_ME_S, G_1major, G_1major_S, G_2major, G_2major_S, " +
                "G_total, G_total_S, G_option1, G_option1_S, G_option2, G_option2_S, G_option3, G_option3_S, " +
                "G_option4, G_option4_S, G_option5, G_option5_S FROM Graduation WHERE S_id = ?";

        try (Connection conn = DriverManager.getConnection(url, dbuser, dbpassword);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String[] keys = {"G_LB", "G_CL", "G_ME", "G_1major", "G_2major", "G_total", "G_option1", "G_option2", "G_option3", "G_option4", "G_option5"};
                    for (String key : keys) {
                        data.put(key, new Integer[]{rs.getInt(key), rs.getInt(key + "_S")});
                    }
                }
            }
        }

        return data;
    }
}
