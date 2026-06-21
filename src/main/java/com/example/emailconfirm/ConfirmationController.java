package com.example.emailconfirm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfirmationController {

    @Autowired
    private ExcelService excelService;

    @GetMapping("/confirm")
    public String confirmEmail(@RequestParam("username") String username,
                               @RequestParam("email") String email) {
        
        boolean success = excelService.confirmEmail(username, email);
        
        if (success) {
            return "<html><body><h1>Success!</h1>" +
                   "<p>Thank you, " + username + ". Your primary email has been confirmed as: <b>" + email + "</b>.</p>" +
                   "<p>The Excel file has been updated.</p></body></html>";
        } else {
            return "<html><body><h1>Error</h1>" +
                   "<p>Sorry, we could not confirm your email or the user was not found.</p></body></html>";
        }
    }
}
