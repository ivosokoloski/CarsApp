package mk.ukim.finki.wp.shopapp.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.shopapp.model.LikedCars;
import mk.ukim.finki.wp.shopapp.service.LikedCarsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/liked-cars")
public class LikedCarsController {

    private final LikedCarsService likedCarsService;

    public LikedCarsController(LikedCarsService likedCarsService) {
        this.likedCarsService = likedCarsService;
    }

    @GetMapping
    public String getLikedCarsPage(
            @RequestParam(required = false) String error,
            HttpServletRequest req,
            Model model
    ) {
        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }
        String username = req.getRemoteUser();
        LikedCars likedCars = likedCarsService.getActiveLikedCars(username);
        model.addAttribute("cars", this.likedCarsService.listAllCarsInLikedCars(likedCars.getId()));
        model.addAttribute("bodyContent", "liked-cars");
        return "liked-cars";
    }

    @PostMapping("/add-likedCar/{id}")
    public String addLikedCar(@PathVariable Long id, HttpServletRequest req) {
        try {
            String username = req.getRemoteUser();
            if (!likedCarsService.isCarLikedByUser(username, id)) {
                likedCarsService.addCarToLikedCars(username, id);
            }
            return "redirect:/liked-cars";
        } catch (RuntimeException exception) {
            return "redirect:/liked-cars?error=" + exception.getMessage();
        }
    }
    @PostMapping("/remove/{id}")
    public String removeLikedCar(@PathVariable Long id, HttpServletRequest req) {
        String username = req.getRemoteUser();
        likedCarsService.removeCarFromLikedCars(username, id);
        return "redirect:/liked-cars";
    }
}
