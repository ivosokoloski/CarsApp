package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CarService {

    List<Car> filterCars(String brand, String carModel, String bodyType, Double price, String year) ;
    List<String> listAllBrands();
    List<String> listAllModels();
    List<String> listAllBodyTypes();
    List<String> listAllYears();
    List<Car> listAll();

    Car findById(Long id);

    Car create(String brand, String model, String bodyType, String year, Double price, String description, String imageUrl);

    Car update(Long id, String brand, String model, String bodyType, String year, Double price, String description, String imageUrl);

    void delete(Long id);

}