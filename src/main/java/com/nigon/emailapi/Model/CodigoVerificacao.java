package com.nigon.emailapi.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class CodigoVerificacao {

    private String codigo;
    private Instant expiracao;

}
