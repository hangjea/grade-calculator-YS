package com.demo.demo.controller;

import com.demo.demo.dao.AdminCourseUploadDAO;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Controller
@RequestMapping("/CourseUpload")
public class AdminUploadController {

    private final AdminCourseUploadDAO adminCourseUploadDAO;

    public AdminUploadController(AdminCourseUploadDAO adminCourseUploadDAO) {
        this.adminCourseUploadDAO = adminCourseUploadDAO;
    }

    @PostMapping
    public String handleFileUpload(@RequestParam("fileUpload") MultipartFile file, RedirectAttributes redirectAttributes) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "파일을 선택해 주세요.");
            return "redirect:/";
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "유효하지 않은 파일 이름입니다.");
            return "redirect:/";
        }

        String tableName = originalFilename.split("\\.")[0].replaceAll("[^a-zA-Z0-9_]", "");
        if (tableName.equalsIgnoreCase("report") || tableName.equalsIgnoreCase("student")) {
            redirectAttributes.addFlashAttribute("message", "해당 테이블 이름은 사용할 수 없습니다.");
            return "redirect:/";
        }

        try {
            File convFile = Files.createTempFile(null, null).toFile();
            file.transferTo(convFile);

            try (FileInputStream fis = new FileInputStream(convFile); Workbook workbook = new XSSFWorkbook(fis)) {
                Sheet sheet = workbook.getSheetAt(0);
                Iterator<Row> rows = sheet.iterator();

                List<String> columns = new ArrayList<>();
                List<List<String>> rowsData = new ArrayList<>();

                if (rows.hasNext()) {
                    Row headerRow = rows.next();
                    headerRow.forEach(cell -> columns.add(cell.getStringCellValue()));
                }

                while (rows.hasNext()) {
                    Row row = rows.next();
                    List<String> rowData = IntStream.range(0, columns.size())
                            .mapToObj(i -> {
                                Cell cell = row.getCell(i, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                                return cell.toString().trim();
                            })
                            .collect(Collectors.toList());
                    rowsData.add(rowData);
                }

                adminCourseUploadDAO.createTable(tableName, columns);
                adminCourseUploadDAO.saveCourses(tableName, columns, rowsData);
            }

            redirectAttributes.addFlashAttribute("message", "파일이 업로드되고 처리되었습니다!");
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("message", "파일 업로드 및 처리에 실패했습니다.");
        }

        return "redirect:/";
    }
}
