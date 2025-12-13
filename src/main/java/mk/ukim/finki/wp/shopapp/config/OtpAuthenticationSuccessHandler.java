package mk.ukim.finki.wp.shopapp.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import mk.ukim.finki.wp.shopapp.service.EmailService;
import mk.ukim.finki.wp.shopapp.service.OtpService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OtpAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final OtpService otpService;
    private final EmailService emailService;

    public OtpAuthenticationSuccessHandler(UserRepository userRepository, OtpService otpService, EmailService emailService) {
        this.userRepository = userRepository;
        this.otpService = otpService;
        this.emailService = emailService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();

        if (!user.isEnabled()) { // ако user не е верификуван
            String otp = otpService.generateOtp(user);
            user.setOtp(otp);
            user.setOtpExpiry(java.time.LocalDateTime.now().plusMinutes(5));
            userRepository.save(user);

            emailService.sendOtpMail(user.getEmail(), otp);

            request.getSession().setAttribute("OTP_USERNAME", username);
            SecurityContextHolder.clearContext(); // спречи login
            response.sendRedirect("/verify-otp");
        } else {
            // веќе е активиран
            response.sendRedirect("/Cars");
        }
    }
}