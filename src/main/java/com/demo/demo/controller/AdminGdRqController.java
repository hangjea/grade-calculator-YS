package com.demo.demo.controller;

import com.demo.demo.dao.AdminGdRqDAO;
import com.demo.demo.entity.GraduationRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin_GdRq")
@SessionAttributes("selectedTable")
public class AdminGdRqController {

    @Autowired
    private AdminGdRqDAO adminGdRqDAO;

    @GetMapping
    public String showGdRqForm(Model model) {
        List<String> gdRqTables = adminGdRqDAO.getTables("GR_%");
        model.addAttribute("tables", gdRqTables);
        model.addAttribute("requirements", null);
        return "admin_GdRq";
    }

    @PostMapping("/loadTable")
    @ResponseBody
    public List<GraduationRequirement> loadTable(@RequestParam String tableName, Model model) {
        model.addAttribute("selectedTable", tableName);
        return adminGdRqDAO.getTableContents(tableName);
    }

    @PostMapping("/updateRow")
    @ResponseBody
    public String updateRow(@SessionAttribute("selectedTable") String tableName, @RequestBody Map<String, String> rowData) {
        adminGdRqDAO.updateRow(tableName, rowData);
        return "{\"status\":\"success\"}";
    }

    @PostMapping("/deleteRow")
    @ResponseBody
    public String deleteRow(@SessionAttribute("selectedTable") String tableName, @RequestBody Map<String, String> rowData) {
        adminGdRqDAO.deleteRow(tableName, rowData);
        return "{\"status\":\"success\"}";
    }
}
