package com.neel.opl.auth_service.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendPasswordResetEmail(String toEmail, String resetLink) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(toEmail);
        helper.setSubject("Password Reset Request");
        helper.setText(buildEmailBody(resetLink), true);

        mailSender.send(message);
    }

    private String buildEmailBody(String resetLink) {
        return """
                <html>
                  <body style="font-family: Arial, sans-serif; padding: 20px;">
                    <h2>Password Reset</h2>
                    <p>You requested a password reset. Click the link below to set a new password.</p>
                    <p>This link will expire in 5 minutes.</p>
                    <a href="%s" style="background:#4CAF50;color:white;padding:10px 20px;text-decoration:none;border-radius:4px;">
                      Reset Password
                    </a>
                    <p style="margin-top:20px;color:#888;">If you did not request this, please ignore this email.</p>
                  </body>
                </html>
                """.formatted(resetLink);
    }
}
