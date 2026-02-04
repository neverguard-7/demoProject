package com.example.demo.mail;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * Simple mail sender for the demo endpoint.
 */
@Service
public class MailService {
    private final JavaMailSender mailSender;
    private final MailProperties mailProperties;

    public MailService(JavaMailSender mailSender, MailProperties mailProperties) {
        this.mailSender = mailSender;
        this.mailProperties = mailProperties;
    }

    /**
     * Compose and send a demo email with the provided content.
     *
     * @param content message body for the demo mail
     */
    public void sendDemoMail(String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(mailProperties.getTo());
        message.setSubject(mailProperties.getSubject());
        message.setText(content);
        mailSender.send(message);
    }
}
