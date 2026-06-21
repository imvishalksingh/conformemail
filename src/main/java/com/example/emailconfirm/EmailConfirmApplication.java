package com.example.emailconfirm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmailConfirmApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmailConfirmApplication.class, args);
        System.out.println("=================================================");
        System.out.println("Application Started Successfully.");
        System.out.println("You can trigger sending emails by visiting:");
        System.out.println("http://localhost:8080/trigger");
        System.out.println("=================================================");
    }
}
