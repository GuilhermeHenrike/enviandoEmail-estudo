package com.nigon.emailapi.Service;

import com.nigon.emailapi.DTO.EmailRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;
    private final CodigoService codigoService;

    public void enviarEmail(EmailRequest request) {

        String codigo = codigoService.gerarCodigo();
        codigoService.armazenarCodigo(request.getTo(), codigo);

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("mailsender.nigon@gmail.com");
        message.setTo(request.getTo());

        message.setSubject("Seu código de verificação");
        message.setText("Olá! Seu código de verificação é: " + codigo
                + "\n\nEsse código é válido por 5 minutos. Não compartilhe com ninguém.");

        javaMailSender.send(message);
    }

}

/* SimpleMailMessage (Spring Mail)

É uma classe do Spring responsável por representar um email simples.
Ela armazena as informações necessárias para montar uma mensagem antes do envio.

    1. Principais atributos

        - From: remetente do email.
        - To: destinatário do email.
        - ReplyTo: endereço para respostas.
        - Cc: destinatários em cópia.
        - Bcc: destinatários em cópia oculta.
        - Subject: assunto do email.
        - Text: conteúdo textual do email.
        - SentDate: data de envio.

    2. Métodos Setters

        São utilizados para definir ou modificar os valores dos atributos.

        - setFrom()
        - setTo()
        - setReplyTo()
        - setCc()
        - setBcc()
        - setSubject()
        - setText()
        - setSentDate()

    3. Métodos Getters

        São utilizados para consultar ou retornar os valores dos atributos.

        - getFrom()
        - getTo()
        - getReplyTo()
        - getCc()
        - getBcc()
        - getSubject()
        - getText()
        - getSentDate()

    4. Diferença entre as classes

        - SimpleMailMessage: monta e armazena os dados do email.
        - JavaMailSender: realiza o envio do email. */