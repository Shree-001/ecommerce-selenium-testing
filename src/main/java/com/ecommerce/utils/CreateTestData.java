package com.ecommerce.utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class CreateTestData {

    public static void main(String[] args) {
        String testDataDir = "src/test/resources/testdata";
        String filePath = testDataDir + "/users.xlsx";

        File dir = new File(testDataDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("LoginData");

        // Headers
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("email");
        headerRow.createCell(1).setCellValue("password");
        headerRow.createCell(2).setCellValue("expectedResult");

        // Row 1
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("testuser_shree@gmail.com");
        row1.createCell(1).setCellValue("Test@1234");
        row1.createCell(2).setCellValue("success");

        // Row 2
        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("wrong@test.com");
        row2.createCell(1).setCellValue("WrongPass");
        row2.createCell(2).setCellValue("failure");

        // Row 3
        Row row3 = sheet.createRow(3);
        row3.createCell(0).setCellValue("");
        row3.createCell(1).setCellValue("Test@1234");
        row3.createCell(2).setCellValue("failure");

        // Row 4
        Row row4 = sheet.createRow(4);
        row4.createCell(0).setCellValue("testuser_shree@gmail.com");
        row4.createCell(1).setCellValue("");
        row4.createCell(2).setCellValue("failure");

        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
            System.out.println("Test data successfully created at " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
