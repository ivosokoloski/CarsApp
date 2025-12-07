package mk.ukim.finki.wp.shopapp.repository;

import mk.ukim.finki.wp.shopapp.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrand(String brand);
    @Query("SELECT c FROM Car c " +
            "WHERE (:brand IS NULL OR c.brand = :brand) " +
            "AND (:carModel IS NULL OR c.carModel = :carModel) " +
            "AND (:bodyType IS NULL OR c.bodyType = :bodyType) " +
            "AND (:price IS NULL OR c.price <= :price) " +
            "AND (:year IS NULL OR c.year = :year)")
    List<Car> filterCars(
            @Param("brand") String brand,
            @Param("carModel") String carModel,
            @Param("bodyType") String bodyType,
            @Param("price") Double price,
            @Param("year") String year
    );


}
