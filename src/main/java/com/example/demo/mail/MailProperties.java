package com.example.demo.mail;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Demo mail configuration bound from {@code demo.mail.*} properties.
 */
@Component
@ConfigurationProperties(prefix = "demo.mail")
public class MailProperties {
    private String to;
    private String subject;

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
