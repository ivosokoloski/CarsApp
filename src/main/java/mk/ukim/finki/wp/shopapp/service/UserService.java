package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.enums.Role;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.service.exceptions.InvalidArgumentsException;
import mk.ukim.finki.wp.shopapp.service.exceptions.PasswordsDoNotMatchException;
import mk.ukim.finki.wp.shopapp.service.exceptions.UsernameAlreadyExistsException;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User register(String email,String username, String password, String repeatPassword, String name, String phoneNUmber, Role role) throws InvalidArgumentsException, PasswordsDoNotMatchException, UsernameAlreadyExistsException;

    User findByUsername(String username);
}
