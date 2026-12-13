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

}
