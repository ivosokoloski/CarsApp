package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.LikedCars;

import java.util.List;

public interface LikedCarsService {

    List<Car> listAllCarsInLikedCars(Long cartId);

    LikedCars getActiveLikedCars(String username);
    LikedCars addCarToLikedCars(String username, Long productId);

    void removeCarFromLikedCars(String username, Long id);

    boolean isCarLikedByUser(String username, Long id);
}


