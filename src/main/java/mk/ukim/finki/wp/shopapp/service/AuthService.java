package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.service.exceptions.InvalidArgumentsException;

public interface AuthService {
    User login(String username, String password) throws InvalidArgumentsException;
}
