package com.nigon.emailapi.Controller;

import com.nigon.emailapi.DTO.CodigoValidacaoRequest;
import com.nigon.emailapi.DTO.EmailRequest;
import com.nigon.emailapi.Service.CodigoService;
import com.nigon.emailapi.Service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;
    private final CodigoService codigoService;

    @PostMapping
    public void enviarEmail(@Valid @RequestBody EmailRequest request) {
        emailService.enviarEmail(request);
    }

    @PostMapping("/validarCodigo")
    public ResponseEntity<?> verificarCodigo(@Valid @RequestBody CodigoValidacaoRequest request) {
        boolean valido = codigoService.validarCodigo(request.getEmail(), request.getCodigo());

        if (valido) {
            return ResponseEntity.ok("Código válido.");
        } else {
            return ResponseEntity.badRequest().body("Código inválido ou expirado");
        }
    }

}
