package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.model.CarModel;
import mk.ukim.finki.wp.shopapp.repository.CarModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarModelService {

    private final CarModelRepository repository;

    public CarModelService(CarModelRepository repository) {
        this.repository = repository;
    }

    public List<CarModel> getAllModels() { return repository.findAll(); }

    public List<CarModel> getModelsByBrand(String brand) { return repository.findByBrand(brand); }

    public CarModel getModelByName(String carModel) { return repository.findByCarModel(carModel); }
}