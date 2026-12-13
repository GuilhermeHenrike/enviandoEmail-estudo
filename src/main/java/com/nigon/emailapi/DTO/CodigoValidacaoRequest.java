package com.nigon.emailapi.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodigoValidacaoRequest {

    @Email
    @NotBlank(message = "Informe o seu E-Mail")
    private String email;

    @NotBlank(message = "Informe o código")
    @Size(max = 6, min = 6, message = "Digite um código de 6 digitos")
    private String codigo;

}
