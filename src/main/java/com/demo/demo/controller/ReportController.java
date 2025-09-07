package com.demo.demo.controller;

import com.demo.demo.dao.ReportDao;
import com.demo.demo.entity.Report;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ReportController {

    @Autowired
    private ReportDao reportDao;

    @GetMapping("/viewGrade")
    public String viewGrade(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        List<Report> reports = reportDao.findBySId(userId);
        model.addAttribute("reports", reports);
        return "viewGrade";
    }
}
