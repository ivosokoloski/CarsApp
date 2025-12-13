package mk.ukim.finki.wp.shopapp.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    public void sendOtpMail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ivosokoloski4@gmail.com");
        message.setTo(to);
        message.setSubject("OTP Verification");
        message.setText("Вашиот код е: " + otp);
        mailSender.send(message);
    }
}