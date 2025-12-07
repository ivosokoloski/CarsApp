package mk.ukim.finki.wp.shopapp.repository;

import mk.ukim.finki.wp.shopapp.model.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarModelRepository extends JpaRepository<CarModel, Long> {
    List<CarModel> findByBrand(String brand);
    CarModel findByCarModel(String name);
}