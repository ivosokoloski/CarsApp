package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.LikedCars;
import mk.ukim.finki.wp.shopapp.model.enums.LikedCarsStatus;
import mk.ukim.finki.wp.shopapp.model.User;
import mk.ukim.finki.wp.shopapp.repository.CarRepository;
import mk.ukim.finki.wp.shopapp.repository.LikedCarsRepository;
import mk.ukim.finki.wp.shopapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikedCarsServiceImpl implements LikedCarsService {

    private final LikedCarsRepository likedCarsRepository;
    private final UserRepository userRepository;
    private final CarService carService;
    private final CarRepository carRepository;

    public LikedCarsServiceImpl(LikedCarsRepository likedCarsRepository, UserRepository userRepository, CarService carService, CarRepository carRepository) {
        this.likedCarsRepository = likedCarsRepository;
        this.userRepository = userRepository;
        this.carService = carService;
        this.carRepository = carRepository;
    }

    @Override
    public List<Car> listAllCarsInLikedCars(Long cartId) {
        LikedCars likedCars = likedCarsRepository.findById(cartId)
                .orElseThrow();
        return likedCars.getCars();
    }

    @Override
    public LikedCars getActiveLikedCars(String username) {
        User user = userRepository.findByUsernameIgnoreCase(username).orElseThrow();

        return this.likedCarsRepository
                .findByUserAndStatus(user, LikedCarsStatus.CREATED)
                .orElseGet(() -> {
                    LikedCars likedCars = new LikedCars(user);
                    return this.likedCarsRepository.save(likedCars);
                });
    }


    @Override
    public LikedCars addCarToLikedCars(String username, Long productId) {
        LikedCars likedCars = this.getActiveLikedCars(username);
        Car car = this.carService.findById(productId);
        if (likedCars.getCars()
                .stream().anyMatch(i -> i.getId().equals(productId))) ;
        likedCars.getCars().add(car);
        return this.likedCarsRepository.save(likedCars);
    }

    @Override
    public void removeCarFromLikedCars(String username, Long id) {
        LikedCars likedCars = getActiveLikedCars(username);
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!likedCars.getCars().contains(car)) {
            throw new RuntimeException("Car is not in liked list");
        }

        likedCars.getCars().remove(car);
        likedCarsRepository.save(likedCars);
    }

    @Override
    public boolean isCarLikedByUser(String username, Long id) {
        LikedCars liked = likedCarsRepository.findByUserUsername(username);
        return liked.getCars()
                .stream()
                .anyMatch(c -> c.getId().equals(id));
    }


}
