package com.example.demo.mail;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Map;

/**
 * REST endpoints for triggering demo mail sends.
 */
@RestController
@RequestMapping("/mail")
public class MailController {
    private final MailService mailService;

    public MailController(MailService mailService) {
        this.mailService = mailService;
    }

    /**
     * Send a demo email, optionally using the content from the request body.
     *
     * @param body optional JSON body containing "content"
     * @return status payload indicating the send operation was triggered
     */
    @PostMapping("/demo")
    public ResponseEntity<Map<String, String>> sendDemo(@RequestBody(required = false) Map<String, String> body) {
        String content = "邮件发送演示：" + LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        if (body != null && body.containsKey("content")) {
            content = body.get("content");
        }
        mailService.sendDemoMail(content);
        return ResponseEntity.ok(Collections.singletonMap("status", "sent"));
    }
}
