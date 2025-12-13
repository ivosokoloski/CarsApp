package mk.ukim.finki.wp.shopapp.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.model.enums.Role;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import mk.ukim.finki.wp.shopapp.service.EmailService;
import mk.ukim.finki.wp.shopapp.service.OtpService;
import mk.ukim.finki.wp.shopapp.service.exceptions.InvalidArgumentsException;
import mk.ukim.finki.wp.shopapp.service.exceptions.PasswordsDoNotMatchException;
import mk.ukim.finki.wp.shopapp.service.UserService;
import mk.ukim.finki.wp.shopapp.service.exceptions.UsernameAlreadyExistsException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/register")

public class RegisterController {
    private final UserService userService;
    private final OtpService otpService;
    private final EmailService emailService;
    private final UserRepository userRepository;


    public RegisterController(UserService userService, OtpService otpService, EmailService emailService, UserRepository userRepository) {
        this.userService = userService;
        this.otpService = otpService;
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String getRegisterPage(Model model) {
        model.addAttribute("bodyContent", "register");
        return "master-template";
    }

    @PostMapping
    public String register(
            @RequestParam String name,
            @RequestParam String PhoneNumber,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String repeatPassword,
            @RequestParam String email, HttpServletRequest request,
            Model model) {

        try {
            // Креирај user но НЕ го активирај
            User user = userService.register(email, username, password, repeatPassword, name, PhoneNumber, Role.ROLE_USER);
            user.setEnabled(false);

            // Генерирај OTP и зачувај
            String otp = otpService.generateOtp(user);
            user.setOtp(otp);
            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
            userRepository.save(user);

            // Испрати OTP на email
            emailService.sendOtpMail(email, otp);
            request.getSession().setAttribute("OTP_USERNAME", user.getUsername());


            // Врати порака да се логира
            return "redirect:/verify-otp";

        } catch (RuntimeException | InvalidArgumentsException | PasswordsDoNotMatchException |
                 UsernameAlreadyExistsException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("bodyContent", "register");
            return "master-template";
        }
    }
}