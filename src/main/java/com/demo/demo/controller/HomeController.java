package com.demo.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }


    @GetMapping("/menu")
    public String menu() {
        return "menu";
    }

    @GetMapping("/admin_upload_GdRq")
    public String adminUploadGdRq() {
        return "admin_upload_GdRq";
    }


    @GetMapping("/detail_Gd")
    public String detailGd() {
        return "detail_Gd";
    }

    @GetMapping("/getGraduationDetails")
    public String getGraduationDetails() {
        return "getGraduationDetails";
    }
}
