package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.CarModel;
import mk.ukim.finki.wp.shopapp.repository.CarModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface CarModelService {
    List<CarModel> findAll();
    List<CarModel> findByBrand(String brand);
    CarModel save(String brand, String model, String bodyType);
    void initData();
}