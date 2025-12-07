package mk.ukim.finki.wp.shopapp.service;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.shopapp.model.CarModel;
import mk.ukim.finki.wp.shopapp.repository.CarModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CarModelServiceImpl implements CarModelService {

    private final CarModelRepository repo;

    public CarModelServiceImpl(CarModelRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CarModel> findAll() {
        return repo.findAll();
    }

    @Override
    public List<CarModel> findByBrand(String brand) {
        return repo.findByBrand(brand);
    }

    @Override
    public CarModel save(String brand, String model, String bodyType) {
        CarModel cm = new CarModel(brand, model, bodyType);
        return repo.save(cm);
    }

    @Override
    @PostConstruct
    public void initData() {
        if (repo.count() == 0) {
            repo.save(new CarModel( "BMW", "X5", "SUV"));
            repo.save(new CarModel( "BMW", "M3", "Sedan"));
            repo.save(new CarModel( "AUDI", "A6", "Sedan"));
            repo.save(new CarModel( "MERCEDES", "C_CLASS", "Sedan"));
        }
    }
}