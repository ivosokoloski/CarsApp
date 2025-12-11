package mk.ukim.finki.wp.shopapp.web;

import mk.ukim.finki.wp.shopapp.model.enums.Role;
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

@Controller
@RequestMapping("/register")

public class RegisterController {
    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getRegisterPage(Model model) {
        model.addAttribute("bodyContent", "register");
        return "master-template";
    }

    @PostMapping
    public String register(@RequestParam String name,
                           @RequestParam String surname,
                           @RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String repeatPassword,
                           Model model) throws PasswordsDoNotMatchException, UsernameAlreadyExistsException, InvalidArgumentsException {

        try {
            this.userService.register(username, password, repeatPassword, name, surname, Role.ROLE_USER);
            return "redirect:/login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("bodyContent", "register");
            return "master-template";
        }

    }

}
