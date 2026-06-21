package com.example.emailconfirm;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelService {

    @Value("${app.excel.file-path}")
    private String excelFilePath;

    /**
     * Reads users from the Excel file.
     * Expects columns: sr_no, username, email1, email2, confirmed_email.
     */
    public List<User> readUsers() {
        List<User> users = new ArrayList<>();
        File file = new File(excelFilePath);
        
        if (!file.exists()) {
            System.err.println("Excel file not found at " + excelFilePath);
            return users;
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {
             
            Sheet sheet = workbook.getSheetAt(0);
            
            // Assuming row 0 is header
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                String srNo = getCellValue(row.getCell(0));
                String username = getCellValue(row.getCell(1));
                String email1 = getCellValue(row.getCell(2));
                String email2 = getCellValue(row.getCell(3));
                String confirmed = getCellValue(row.getCell(4));
                
                if (username != null && !username.isEmpty()) {
                    User user = new User(srNo, username, email1, email2);
                    user.setConfirmedEmail(confirmed);
                    users.add(user);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return users;
    }

    /**
     * Updates the 'confirmed_email' column (index 4) for the given username.
     * Thread-safe to prevent concurrent modification issues.
     */
    public synchronized boolean confirmEmail(String username, String emailToConfirm) {
        File file = new File(excelFilePath);
        if (!file.exists()) {
            return false;
        }

        boolean updated = false;

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {
             
            Sheet sheet = workbook.getSheetAt(0);
            
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                String cellUsername = getCellValue(row.getCell(1));
                if (username.equals(cellUsername)) {
                    Cell confirmCell = row.getCell(4);
                    if (confirmCell == null) {
                        confirmCell = row.createCell(4);
                    }
                    confirmCell.setCellValue(emailToConfirm);
                    updated = true;
                    break;
                }
            }
            
            if (updated) {
                try (FileOutputStream fos = new FileOutputStream(file)) {
                    workbook.write(fos);
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        
        return updated;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return null;
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((long) cell.getNumericCellValue());
            default:
                return cell.toString();
        }
    }
}
