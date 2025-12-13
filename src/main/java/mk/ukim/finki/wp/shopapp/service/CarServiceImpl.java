package mk.ukim.finki.wp.shopapp.service;

import mk.ukim.finki.wp.shopapp.model.Car;
import mk.ukim.finki.wp.shopapp.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }
    public List<Car> filterCars(String brand, String carModel, String bodyType, Double price, String year) {
        return carRepository.filterCars(brand, carModel, bodyType, price, year);
    }
    public List<String> listAllBrands() {
        return carRepository.findAll()
                .stream()
                .map(Car::getBrand)
                .distinct()
                .toList();
    }

    @Override
    public List<String> listAllModels() {
        return carRepository.findAll()
                .stream()
                .map(Car::getCarModel)
                .distinct()
                .toList();
    }

    @Override
    public List<String> listAllBodyTypes() {
        return carRepository.findAll()
                .stream()
                .map(Car::getBodyType)
                .distinct()
                .toList();
    }

    @Override
    public List<String> listAllYears() {
        return carRepository.findAll()
                .stream()
                .map(Car::getYear)
                .distinct()
                .toList();
    }

    @Override
    public List<Car> listAll() {
        return carRepository.findAll();
    }

    @Override
    public Car findById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }

    @Override
    public Car create(String brand, String model, String bodyType, String year, Double price, String description, String imageUrl) {
        Car car = new Car(brand, model, bodyType, year, price);
        return carRepository.save(car);
    }

    @Override
    public Car update(Long id, String brand, String model, String bodyType, String year, Double price, String description, String imageUrl) {
        Car car = findById(id);

        car.setBrand(brand);
        car.setCarModel(model);
        car.setBodyType(bodyType);
        car.setYear(year);
        car.setPrice(price);

        return carRepository.save(car);
    }

    @Override
    public void delete(Long id) {
        carRepository.deleteById(id);
    }
}