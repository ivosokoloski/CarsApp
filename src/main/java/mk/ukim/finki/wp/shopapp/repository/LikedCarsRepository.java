package mk.ukim.finki.wp.shopapp.repository;


import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.LikedCars;
import mk.ukim.finki.wp.shopapp.model.enums.LikedCarsStatus;
import mk.ukim.finki.wp.shopapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LikedCarsRepository extends JpaRepository<LikedCars, Long> {

    Optional<LikedCars> findByUserAndStatus(User user, LikedCarsStatus shoppingCartStatus);
    LikedCars findByUserUsername(String username);
}
