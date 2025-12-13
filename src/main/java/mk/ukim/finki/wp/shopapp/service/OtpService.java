package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpService {

    private final UserRepository userRepository;
    private final SecureRandom random = new SecureRandom();

    public OtpService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String generateOtp(User user) {
        String otp = String.format("%06d", random.nextInt(1_000_000));

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5)); // трае 5 минути

        userRepository.save(user);

        return otp;
    }

    public boolean validateOtp(User user, String otp) {
        if (user.getOtp() == null) return false;
        if (!user.getOtp().equals(otp)) return false;
        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) return false;

        // ако е валидно → бриши го
        user.setOtp(null);
        user.setOtpExpiry(null);
        userRepository.save(user);

        return true;
    }
}