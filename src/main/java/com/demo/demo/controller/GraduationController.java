package com.demo.demo.controller;

import com.demo.demo.dao.GraduationDao;
import com.demo.demo.entity.Graduation;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class GraduationController {

    @Autowired
    private GraduationDao graduationDao;

    @GetMapping("/viewGdRq")
    public String viewGraduationRequirements(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        List<Graduation> graduationRequirements = graduationDao.findBySId(userId);
        model.addAttribute("graduationRequirements", graduationRequirements);
        return "viewGdRq";
    }

    @PostMapping("/calculateGdRq")
    public String calculateGraduationRequirements(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        boolean updateRequired = false;
        int generatedGId = 0;

        // 언어 인증 검사
        if (graduationDao.checkCourses(userId) > 0) {
            updateRequired = true;
        }

        // 대체 과목 검사
        if (!updateRequired && graduationDao.checkSubstituteCourses(userId) >= 2) {
            updateRequired = true;
        }

        // 언어 인증 업데이트
        if (updateRequired) {
            graduationDao.updateLanguageCertification(userId);
        }

        // 새로운 Graduation 행 추가
        generatedGId = graduationDao.insertGraduation(userId);

        // G_LB 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_LB", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 10 AND 20");

        // G_CL 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_CL", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 31 AND 38");

        // G_ME 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_ME", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 40 AND 47");

        // G_1major 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_1major", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `MajorCourse-2021-SW` AS M ON R.R_code = M.C_code");

        // G_2major 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_2major", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `MajorCourse-2021-SWD` AS M ON R.R_code = M.C_code");

        // G_total 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_total", "SELECT SUM(R.R_credits) FROM Report AS R WHERE R.S_id = '" + userId + "'");

        // G_option1 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_option1", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 100 AND 129");

        // G_option2 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_option2", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 120 AND 139");

        // G_option3 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_option3", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 140 AND 159");

        // G_option4 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_option4", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 160 AND 179");

        // G_option5 업데이트
        graduationDao.updateGraduationField(generatedGId, "G_option5", "SELECT SUM(R.R_credits) FROM Report AS R JOIN `GR-2021-SW-SWD` AS G ON R.R_code LIKE CONCAT(G.GR_code, '%') WHERE G.GR_id BETWEEN 180 AND 199");

        // History 테이블에 새로운 행 추가
        graduationDao.insertHistory(userId, generatedGId);

        // 업데이트된 졸업 요건 목록 조회
        List<Graduation> graduationRequirements = graduationDao.findBySId(userId);
        model.addAttribute("graduationRequirements", graduationRequirements);
        return "viewGdRq";
    }
}
