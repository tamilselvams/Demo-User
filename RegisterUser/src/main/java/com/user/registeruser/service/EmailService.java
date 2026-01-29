package com.user.registeruser.service;

import com.user.registeruser.entity.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void sendConfirmationEmail(User user) throws MessagingException {
        String subject = "Account Verification";
        String verificationLink = "http://localhost:8080/register/verify/" + user.getId();

        String body = "Hello " + user.getUsername() +
                " your account has been successfully created<br>" +
                "Click <a href=\"" + verificationLink + "\">here</a> " +
                "to verify your account";

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setTo(user.getEmail());
        helper.setSubject(subject);
        helper.setText(body, true);

        javaMailSender.send(mimeMessage);
    }


}
