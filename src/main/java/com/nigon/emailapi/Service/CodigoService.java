package com.nigon.emailapi.Service;

import com.nigon.emailapi.Model.CodigoVerificacao;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
public class CodigoService {

    // GERADOR DO CODIGO
    private final SecureRandom secureRandom = new SecureRandom();

    // ARMAZENA CHAVE (EMAIL) E VALOR (CODIGO)
    private final Map<String, CodigoVerificacao> codigos = new HashMap<>();

    public String gerarCodigo() {
        return String.format("%06d", secureRandom.nextInt(1_000_000));
    }

    public void armazenarCodigo(String email, String codigo) {

        Instant expirarCodigo = Instant.now().plusSeconds(300);
        // transforma o texto num codigo com validade
        CodigoVerificacao verificacao = new CodigoVerificacao(codigo, expirarCodigo);

        codigos.put(email, verificacao);
    }

    public String buscarCodigo(String email) {
        CodigoVerificacao temCodigo = codigos.get(email);

        if (temCodigo == null) {
            return null;
        }

        // checa se o codigo ainda esta com a expiracao valida
        if (!Instant.now().isBefore(temCodigo.getExpiracao())) {
            codigos.remove(email);
            return null;
        }

        return temCodigo.getCodigo();
    }

    public boolean validarCodigo(String email, String codigo) {

        String codigoUsuario = buscarCodigo(email);

        if (codigoUsuario == null) {
            return false;
        }

        if (codigoUsuario.equals(codigo)) {
            codigos.remove(email);
            return true;
        }

        return false;
    }

}
