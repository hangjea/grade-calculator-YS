package com.demo.demo.controller;

import com.demo.demo.dao.GraduationViewDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@Controller
public class GraduationViewController {

    @Autowired
    private GraduationViewDao graduationViewDao;

    @GetMapping("/viewGdRq2")
    public String viewGdRq2(HttpSession session, Model model) {
        String studentId = (String) session.getAttribute("userID");

        try {
            Map<String, Integer[]> data = graduationViewDao.getGraduationData(studentId);
            String[] labels = {"교양기초 수료 상황", "대학교양수료 상황", "전공탐색수료 상황", "제1전공 상황", "제2전공 상황", "졸업학점 상황", "AI 빅데이터 트랙 상황", "AI미디어 트랙 상황", "AI 빅데이터 트랙 상황", "스마트IoT 트랙 상황", "정보보안 트랙 상황"};
            Map<String, String> labelMap = new HashMap<>();
            String[] keys = {"G_LB", "G_CL", "G_ME", "G_1major", "G_2major", "G_total", "G_option1", "G_option2", "G_option3", "G_option4", "G_option5"};
            for (int i = 0; i < labels.length; i++) {
                labelMap.put(keys[i], labels[i]);
            }
            model.addAttribute("data", data);
            model.addAttribute("labelMap", labelMap);
        } catch (Exception e) {
            model.addAttribute("error", "Error retrieving data: " + e.getMessage());
        }

        return "viewGdRq2";
    }
}
