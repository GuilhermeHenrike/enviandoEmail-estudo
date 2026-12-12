package com.nigon.emailapi.Controller;

import com.nigon.emailapi.DTO.EmailRequest;
import com.nigon.emailapi.Service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    @PostMapping
    public void enviarEmail(@Valid @RequestBody EmailRequest request) {
        emailService.enviarEmail(request);
    }

}
