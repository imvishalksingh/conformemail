package com.example.emailconfirm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.List;

@RestController
public class JobController {

    @Autowired
    private ExcelService excelService;

    @Autowired
    private EmailService emailService;

    @Value("${app.excel.file-path}")
    private String excelFilePath;

    @GetMapping("/trigger")
    public String triggerEmails() {
        try {
            List<User> users = excelService.readUsers();
            if (users.isEmpty()) {
                return "No users found in the Excel file.";
            }

            int count = 0;
            for (User user : users) {
                // We only send emails if they haven't confirmed yet
                if (user.getConfirmedEmail() == null || user.getConfirmedEmail().isEmpty()) {
                    emailService.sendConfirmationEmails(user);
                    count++;
                }
            }
            
            return "<html><body><h1>Emails Sent!</h1><p>Triggered confirmation emails for " + count + " users.</p></body></html>";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error occurred: " + e.getMessage();
        }
    }

    @GetMapping("/download")
    public ResponseEntity<Resource> downloadExcelFile() {
        File file = new File(excelFilePath);
        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(resource);
    }
}
