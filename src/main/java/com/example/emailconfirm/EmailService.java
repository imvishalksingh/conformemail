package com.example.emailconfirm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${app.base-url}")
    private String baseUrl;

    @Value("${spring.mail.username}")
    private String fromEmail;

    /**
     * Sends confirmation emails to both email addresses of the user.
     */
    public void sendConfirmationEmails(User user) {
        if (user.getEmail1() != null && !user.getEmail1().isEmpty()) {
            sendEmail(user.getUsername(), user.getEmail1());
        }
        
        if (user.getEmail2() != null && !user.getEmail2().isEmpty()) {
            sendEmail(user.getUsername(), user.getEmail2());
        }
    }

    private void sendEmail(String username, String emailToConfirm) {
        try {
            String encodedUsername = URLEncoder.encode(username, StandardCharsets.UTF_8.toString());
            String encodedEmail = URLEncoder.encode(emailToConfirm, StandardCharsets.UTF_8.toString());
            
            String confirmLink = baseUrl + "/confirm?username=" + encodedUsername + "&email=" + encodedEmail;

            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(emailToConfirm);
            message.setSubject("Please Confirm Your Primary Email");
            message.setText("Hello " + username + ",\n\n" +
                    "Please click the link below to confirm this email address (" + emailToConfirm + ") as your primary email:\n\n" +
                    confirmLink + "\n\n" +
                    "Thank you!");

            mailSender.send(message);
            System.out.println("Sent confirmation email to: " + emailToConfirm);
            
        } catch (Exception e) {
            System.err.println("Failed to send email to " + emailToConfirm + ": " + e.getMessage());
        }
    }
}
