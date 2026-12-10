package mk.ukim.finki.wp.shopapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    public void sendOtpMail(String to, String otp) {
        log.info("[DEMO режим] Не се праќа е-пошта. OTP кодот за {} е: {}", to, otp);
    }
}
