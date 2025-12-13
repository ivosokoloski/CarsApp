package mk.ukim.finki.wp.shopapp.web;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.CarModel;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.CarRepository;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import mk.ukim.finki.wp.shopapp.service.CarModelService;
import mk.ukim.finki.wp.shopapp.service.CarModelServiceImpl;
import mk.ukim.finki.wp.shopapp.service.CarService;
import mk.ukim.finki.wp.shopapp.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
@RequestMapping("/Cars")
public class CarController {

    private final CarService carService;
    private final CarModelService carModelService;
    private final CarRepository carRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    public CarController(CarService carService, CarModelService carModelService, CarRepository carRepository, UserService userService, UserRepository userRepository) {
        this.carService = carService;
        this.carModelService = carModelService;
        this.carRepository = carRepository;
        this.userService = userService;
        this.userRepository = userRepository;
    }
    @GetMapping
    public String listCars(
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String carModel,
            @RequestParam(required = false) String bodyType,
            @RequestParam(required = false) Double price,
            @RequestParam(required = false) String year,
            Model model) {

        if (error != null) {
            model.addAttribute("error", error);
        }


        brand = (brand == null || brand.equalsIgnoreCase("ALL") || brand.isEmpty()) ? null : brand;
        carModel = (carModel == null || carModel.equalsIgnoreCase("ALL") || carModel.isEmpty()) ? null : carModel;
        bodyType = (bodyType == null || bodyType.equalsIgnoreCase("ALL") || bodyType.isEmpty()) ? null : bodyType;
        year = (year == null || year.equalsIgnoreCase("ALL") || year.isEmpty()) ? null : year;


        List<Car> cars = carService.filterCars(brand, carModel, bodyType, price, year);

        model.addAttribute("cars", cars);
        model.addAttribute("selectedBrand", brand);
        model.addAttribute("selectedModel", carModel);
        model.addAttribute("selectedBodyType", bodyType);
        model.addAttribute("selectedPrice", price);
        model.addAttribute("selectedYear", year);


        model.addAttribute("brands", carService.listAllBrands());
        model.addAttribute("models", carService.listAllModels());
        model.addAttribute("bodyTypes", carService.listAllBodyTypes());
        model.addAttribute("years", carService.listAllYears().stream().sorted());

        return "cars-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        List<CarModel> allModels = carModelService.findAll().stream().distinct().toList();
        model.addAttribute("brands", allModels);
        return "car-form";
    }

    @PostMapping("/add")
    public String saveCar(@RequestParam String brand,
                          @RequestParam("modelName") String modelName ,
                          @RequestParam String bodyType,
                          @RequestParam String year,
                          @RequestParam String description,
                          @RequestParam String imageUrl,
                          @RequestParam Double price, HttpServletRequest req) {

        Car car = new Car();
        String username = req.getRemoteUser();
        User user = userService.findByUsername(username);
        car.setBrand(brand);
        car.setCarModel(modelName);
        car.setBodyType(bodyType);
        car.setYear(year);
        car.setPrice(price);
        car.setDescription(description);
        car.setImageUrl(imageUrl);
        car.setUser(user);
        carRepository.save(car);
        user.addCar(car);
        userRepository.save(user);
        return "redirect:/Cars";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Car car = carService.findById(id);
        model.addAttribute("car", car);
        model.addAttribute("brands", carModelService.findAll());
        model.addAttribute("models", carModelService.findByBrand(car.getBrand()).stream().distinct());

        return "car-form-edit";
    }

    @PostMapping("/edit/{id}")
    public String updateCar(@PathVariable Long id,
                            @RequestParam String brand,
                            @RequestParam("modelName") String modelName,
                            @RequestParam String bodyType,
                            @RequestParam String year,
                            @RequestParam String description,
                            @RequestParam String imageUrl,
                            @RequestParam Double price) {

        Car car = carRepository.findById(id).orElseThrow(() ->
                new IllegalArgumentException("Car not found: " + id));

        car.setBrand(brand);
        car.setCarModel(modelName);
        car.setBodyType(bodyType);
        car.setDescription(description);
        car.setImageUrl(imageUrl);
        car.setYear(year);
        car.setPrice(price);

        carRepository.save(car);
        return "redirect:/Cars";
    }

    @PostMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        carService.delete(id);
        return "redirect:/Cars";
    }
    @GetMapping("/car/{id}")
    public String showCarDetails(@PathVariable Long id, Model model) {
        Car car = carService.findById(id);
        model.addAttribute("car", car);

        return "car-details";
    }
}