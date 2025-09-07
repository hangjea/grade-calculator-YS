package com.demo.demo.controller;

import com.demo.demo.dao.StudentDao;
import com.demo.demo.entity.Student;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MypageController {

    @Autowired
    private StudentDao studentDao;

    @GetMapping("/mypage")
    public String showMypage(HttpSession session, Model model) {
        // 세션에서 사용자 ID 가져오기
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            // 사용자 ID가 없으면 로그인 페이지로 리디렉션
            return "redirect:/login";
        }

        // 사용자 정보 가져오기
        Student student = studentDao.findBySId(userId);
        if (student == null) {
            // 사용자 정보를 찾을 수 없으면 에러 페이지로 리디렉션
            return "error";
        }

        // 사용자 정보를 모델에 추가
        model.addAttribute("student", student);
        model.addAttribute("sName", student.getSName()); // 이름 추가
        model.addAttribute("major", student.getSMajor1());
        model.addAttribute("major2", student.getSMajor2());
        model.addAttribute("studentId", student.getSId());
        model.addAttribute("majorStatus", student.getSMajorStatus());
        model.addAttribute("englishCertification", student.getSEn());
        model.addAttribute("sIf", student.getSIf());

        return "mypage"; // mypage.html을 렌더링
    }

    @GetMapping("/updatePassword")
    public String showUpdatePasswordPage(HttpSession session) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }
        return "updatePassword"; // updatePassword.html을 렌더링
    }

    @PostMapping("/updatePassword")
    public String updatePassword(HttpSession session,
                                 @RequestParam("currentPassword") String currentPassword,
                                 @RequestParam("newPassword") String newPassword) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        Student student = studentDao.findBySId(userId);
        if (student == null || !student.getPassword().equals(currentPassword)) {
            return "redirect:/updatePassword?error=true"; // 비밀번호 불일치 에러
        }

        studentDao.updatePassword(userId, newPassword);

        return "redirect:/mypage?passwordUpdated=true"; // 비밀번호 변경 성공
    }

     @GetMapping("/deleteAccount")
    public String showDeleteAccountPage(HttpSession session) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }
        return "deleteAccount"; // deleteAccount.html을 렌더링
    }

    @PostMapping("/deleteAccount")
    public String deleteAccount(HttpSession session) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        studentDao.deleteById(userId);
        session.invalidate(); // 세션 무효화

        return "redirect:/?accountDeleted=true"; // 계정 삭제 성공
    }

    @PostMapping("/updateStudentInfo1")
    public String updateStudentInfo1(HttpSession session,
                                    @RequestParam("sName") String sName,
                                    @RequestParam("major") String major,
                                    @RequestParam("major2") String major2
                                    ) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }


        studentDao.updateSName(userId, sName);
        studentDao.updateSMajor1(userId, major);
        studentDao.updateSMajor2(userId, major2);

        return "redirect:/mypage?infoUpdated=true";
    }

    @PostMapping("/updateStudentInfo2")
    public String updateStudentInfo2(HttpSession session,
                                    @RequestParam("majorStatus") Integer majorStatus,
                                    @RequestParam("englishCertification") Boolean englishCertification,
                                    @RequestParam("sIf") Boolean sIf) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        studentDao.updateSMajorStatus(userId, majorStatus);
        studentDao.updateSEn(userId, englishCertification);
        studentDao.updateSIf(userId, sIf);

        return "redirect:/mypage?infoUpdated=true";
    }


}
