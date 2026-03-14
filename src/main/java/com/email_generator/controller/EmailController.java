package com.email_generator.controller;

import com.email_generator.services.EmailsGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class EmailController {

    private final EmailsGenerator emailsGenerator;

    @GetMapping("emails")
    public String emailGenerator() {
        return emailsGenerator.emailGenerator();
    }
}
