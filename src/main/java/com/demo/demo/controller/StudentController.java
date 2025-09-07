package com.demo.demo.controller;

import com.demo.demo.dao.StudentDao;
import com.demo.demo.entity.Student;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    @Autowired
    private StudentDao studentDao;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("student") Student student,
                                  BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        // Ensure sUpload is set to 0
        student.setSUpload(0);
        studentDao.save(student);
        return "redirect:/";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginStudent(@RequestParam("S_id") String sId,
                               @RequestParam("S_password") String sPassword,
                               Model model, HttpSession session) {
        try {
            Student student = studentDao.findBySIdAndSPassword(sId, sPassword);
            if (student != null) {
                // 로그인 성공 시 세션에 사용자 ID 저장
                session.setAttribute("userID", student.getSId());
                return "redirect:/";
            } else {
                model.addAttribute("error", "Invalid S_id or password.");
                return "login";
            }
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while logging in.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 세션 무효화
        session.invalidate();
        return "redirect:/";
    }
    @PostMapping("/logout")
    public String logoutStudent(HttpServletRequest request) {
        //세션을 삭제
        HttpSession session = request.getSession(false);
        // session이 null이 아니라는건 기존에 세션이 존재했었다는 뜻이므로
        // 세션이 null이 아니라면 session.invalidate()로 세션 삭제해주기.
        if(session != null) {
            session.invalidate();
        }
        return "redirect:/";
        }
}
