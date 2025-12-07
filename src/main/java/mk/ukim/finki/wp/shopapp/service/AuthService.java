package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.User;

public interface AuthService {
    User login(String username, String password) throws InvalidArgumentsException;
}
