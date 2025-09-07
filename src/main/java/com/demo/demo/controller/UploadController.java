package com.demo.demo.controller;

import com.demo.demo.dao.UploadDao;
import com.demo.demo.entity.Report;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Controller
public class UploadController {

    @Autowired
    private UploadDao uploadDao;

    @GetMapping("/upload")
    public String uploadPage() {
        return "upload";
    }

    @PostMapping("/upload")
    public String uploadGrades(@RequestParam("file") MultipartFile file, HttpSession session, RedirectAttributes redirectAttributes) {
        String userId = (String) session.getAttribute("userID");
        if (userId == null) {
            return "redirect:/login";
        }

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();

            // 첫 5줄 건너뛰기
            for (int i = 0; i < 5; i++) {
                if (rowIterator.hasNext()) {
                    rowIterator.next();
                }
            }

            List<Report> reports = new ArrayList<>();

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();

                // 마지막 줄 건너뛰기
                if (!rowIterator.hasNext()) {
                    break;
                }

                String semester = getCellValueAsString(row.getCell(0));
                String type = getCellValueAsString(row.getCell(7));
                String code = getCellValueAsString(row.getCell(8));
                String name = getCellValueAsString(row.getCell(10));
                float credits = Float.parseFloat(getCellValueAsString(row.getCell(13)));
                String score = getCellValueAsString(row.getCell(14));

                Report report = new Report();
                report.setSId(Integer.parseInt(userId));
                report.setRSemester(semester);
                report.setRType(type);
                report.setRCode(code);
                report.setRName(name);
                report.setRCredits(credits);
                report.setRScore(score);

                reports.add(report);
            }
            uploadDao.saveReports(reports);
            redirectAttributes.addFlashAttribute("message", "업로드 성공했습니다.");
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
        return "redirect:/mypage";
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((int) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
