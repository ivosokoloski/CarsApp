package mk.ukim.finki.wp.shopapp.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listCars(
            @RequestParam(required = false) String error,
            HttpServletRequest req,
            Model model) {

        if (error != null) {
            model.addAttribute("error", error);
        }
        String username = req.getRemoteUser();
        User user = userService.findByUsername(username);

        model.addAttribute("cars",user.getCars());
        return "user-info";
    }
}
