package com.demo.demo.controller;

import com.demo.demo.dao.AdminCourseDAO;
import com.demo.demo.entity.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.support.SessionStatus;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin_course")
@SessionAttributes("selectedTable")
public class AdminCourseController {

    @Autowired
    private AdminCourseDAO adminCourseDAO;

    @GetMapping
    public String showCourseForm(Model model) {
        List<String> courseTables = adminCourseDAO.getTables("Course%");
        List<String> majorCourseTables = adminCourseDAO.getTables("MajorCourse%");
        courseTables.addAll(majorCourseTables);
        model.addAttribute("tables", courseTables);
        model.addAttribute("courses", null);
        return "admin_course";
    }

    @PostMapping("/loadTable")
    public String loadTable(@RequestParam String tableName, Model model) {
        List<String> courseTables = adminCourseDAO.getTables("Course%");
        List<String> majorCourseTables = adminCourseDAO.getTables("MajorCourse%");
        courseTables.addAll(majorCourseTables);
        model.addAttribute("tables", courseTables);

        // 테이블 로드 후 세션에 저장
        model.addAttribute("selectedTable", tableName);

        // 테이블 내용 로드
        List<Course> courses = adminCourseDAO.getTableContents(tableName);
        model.addAttribute("courses", courses);
        return "admin_course";
    }

    @PostMapping("/searchCourse")
    public String searchCourse(@RequestParam String C_name,
                               @RequestParam String C_code,
                               @RequestParam String C_type,
                               @RequestParam String C_credits,
                               @SessionAttribute("selectedTable") String selectedTable,
                               Model model) {
        if (selectedTable == null) {
            model.addAttribute("message", "먼저 테이블을 로드하세요.");
            return "admin_course";
        }

        List<Course> courses = adminCourseDAO.searchCourses(selectedTable, C_name, C_code, C_type, C_credits);
        model.addAttribute("courses", courses);

        // 다시 테이블 목록 로드
        List<String> courseTables = adminCourseDAO.getTables("Course%");
        List<String> majorCourseTables = adminCourseDAO.getTables("MajorCourse%");
        courseTables.addAll(majorCourseTables);
        model.addAttribute("tables", courseTables);

        return "admin_course";
    }

    @PostMapping("/updateRow")
    @ResponseBody
    public String updateRow(@SessionAttribute("selectedTable") String tableName, @RequestBody Map<String, String> rowData) {
        adminCourseDAO.updateRow(tableName, rowData);
        return "{\"status\":\"success\"}";
    }

    @PostMapping("/deleteRow")
    @ResponseBody
    public String deleteRow(@SessionAttribute("selectedTable") String tableName, @RequestBody Map<String, String> rowData) {
        adminCourseDAO.deleteRow(tableName, rowData);
        return "{\"status\":\"success\"}";
    }

    @GetMapping("/clearSession")
    public String clearSession(SessionStatus sessionStatus) {
        sessionStatus.setComplete();
        return "redirect:/admin_course";
    }
}
