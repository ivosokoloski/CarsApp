package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import mk.ukim.finki.wp.shopapp.service.exceptions.InvalidArgumentsException;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String username, String password) throws InvalidArgumentsException {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            throw new InvalidArgumentsException();
        }

        return this.userRepository.findByUsernameAndPassword(username, password)
                .orElseThrow(null);
    }
}
