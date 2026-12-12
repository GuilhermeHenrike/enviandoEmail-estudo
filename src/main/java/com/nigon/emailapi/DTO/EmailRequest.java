package com.nigon.emailapi.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailRequest {

    @Email
    @NotBlank(message = "Informe o seu E-Mail")
    private String to;

    @NotBlank(message = "Adicione o assunto do E-Mail")
    private String subject;

    @NotBlank(message = "Adicione uma mensagem para o E-Mail")
    private String body;

}
