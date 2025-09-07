package com.demo.demo.controller;

import com.demo.demo.dao.ViewHistoryDao;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class ViewHistoryController {

    @Autowired
    private ViewHistoryDao viewHistoryDao;

    @GetMapping("/viewHistory")
    public String viewHistory(HttpSession session, Model model) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }
        List<Map<String, Object>> histories = viewHistoryDao.getHistoriesByUserId(userId);
        model.addAttribute("histories", histories);
        return "viewHistory";
    }
}
