package mk.ukim.finki.wp.shopapp.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import mk.ukim.finki.wp.shopapp.service.OtpService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/verify-otp")
public class OtpController {

    private final UserRepository userRepository;
    private final UserDetailsService userDetailsService;

    public OtpController(UserRepository userRepository, UserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.userDetailsService = userDetailsService;
    }

    @GetMapping
    public String getOtpPage() {
        return "verify-otp";
    }

    @PostMapping
    public String verifyOtp(@RequestParam String otp, HttpServletRequest request, Model model) {
        String username = (String) request.getSession().getAttribute("OTP_USERNAME");
        if (username == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(username).orElseThrow();

        if (user.getOtp().equals(otp) && user.getOtpExpiry().isAfter(LocalDateTime.now())) {
            // Активирање на корисникот
            user.setEnabled(true);
            user.setOtp(null);
            user.setOtpExpiry(null);
            userRepository.save(user);
            request.getSession().removeAttribute("OTP_USERNAME");

            // Автоматско логирање
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
            Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(auth);

            // Пренасочување на главната страница
            return "redirect:/cars"; // Замени со страницата каде сакаш да оди
        } else {
            model.addAttribute("error", "Погрешен или истечен код!");
            return "verify-otp";
        }
    }
}
