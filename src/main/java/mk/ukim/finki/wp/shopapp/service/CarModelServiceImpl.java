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
            repo.save(new CarModel("BMW", "SERIES_3", "Sedan"));
            repo.save(new CarModel("BMW", "SERIES_5", "Sedan"));
            repo.save(new CarModel("BMW", "SERIES_7", "Sedan"));
            repo.save(new CarModel("BMW", "X3", "SUV"));
            repo.save(new CarModel("BMW", "X5", "SUV"));
            repo.save(new CarModel("BMW", "X6", "SUV"));
            repo.save(new CarModel("BMW", "M3", "Sedan"));
            repo.save(new CarModel("BMW", "M5", "Sedan"));

// MERCEDES
            repo.save(new CarModel("MERCEDES", "A_CLASS", "Sedan"));
            repo.save(new CarModel("MERCEDES", "C_CLASS", "Sedan"));
            repo.save(new CarModel("MERCEDES", "E_CLASS", "Sedan"));
            repo.save(new CarModel("MERCEDES", "S_CLASS", "Sedan"));
            repo.save(new CarModel("MERCEDES", "GLC", "SUV"));
            repo.save(new CarModel("MERCEDES", "GLE", "SUV"));
            repo.save(new CarModel("MERCEDES", "G_CLASS", "SUV"));
            repo.save(new CarModel("MERCEDES", "AMG_GT", "Coupe"));

// AUDI
            repo.save(new CarModel("AUDI", "A3", "Hatchback"));
            repo.save(new CarModel("AUDI", "A4", "Sedan"));
            repo.save(new CarModel("AUDI", "A5", "Coupe"));
            repo.save(new CarModel("AUDI", "A6", "Sedan"));
            repo.save(new CarModel("AUDI", "A7", "Sportback"));
            repo.save(new CarModel("AUDI", "A8", "Sedan"));
            repo.save(new CarModel("AUDI", "Q3", "SUV"));
            repo.save(new CarModel("AUDI", "Q5", "SUV"));
            repo.save(new CarModel("AUDI", "Q7", "SUV"));
            repo.save(new CarModel("AUDI", "Q8", "SUV"));
            repo.save(new CarModel("AUDI", "RS7", "Sportback"));

// VOLKSWAGEN
            repo.save(new CarModel("VOLKSWAGEN", "GOLF", "Hatchback"));
            repo.save(new CarModel("VOLKSWAGEN", "PASSAT", "Sedan"));
            repo.save(new CarModel("VOLKSWAGEN", "TIGUAN", "SUV"));
            repo.save(new CarModel("VOLKSWAGEN", "TOUAREG", "SUV"));
            repo.save(new CarModel("VOLKSWAGEN", "ARTEON", "Sedan"));

// TOYOTA
            repo.save(new CarModel("TOYOTA", "COROLLA", "Sedan"));
            repo.save(new CarModel("TOYOTA", "CAMRY", "Sedan"));
            repo.save(new CarModel("TOYOTA", "RAV4", "SUV"));
            repo.save(new CarModel("TOYOTA", "HIGHLANDER", "SUV"));
            repo.save(new CarModel("TOYOTA", "PRIUS", "Hatchback"));
            repo.save(new CarModel("TOYOTA", "LAND_CRUISER", "SUV"));

// HONDA
            repo.save(new CarModel("HONDA", "CIVIC", "Sedan"));
            repo.save(new CarModel("HONDA", "ACCORD", "Sedan"));
            repo.save(new CarModel("HONDA", "CRV", "SUV"));
            repo.save(new CarModel("HONDA", "HRV", "SUV"));
            repo.save(new CarModel("HONDA", "PILOT", "SUV"));

// FORD
            repo.save(new CarModel("FORD", "FOCUS", "Sedan"));
            repo.save(new CarModel("FORD", "FIESTA", "Hatchback"));
            repo.save(new CarModel("FORD", "MUSTANG", "Coupe"));
            repo.save(new CarModel("FORD", "EXPLORER", "SUV"));
            repo.save(new CarModel("FORD", "F150", "Pickup"));

// CHEVROLET
            repo.save(new CarModel("CHEVROLET", "MALIBU", "Sedan"));
            repo.save(new CarModel("CHEVROLET", "CAMARO", "Coupe"));
            repo.save(new CarModel("CHEVROLET", "SILVERADO", "Pickup"));
            repo.save(new CarModel("CHEVROLET", "EQUINOX", "SUV"));

// NISSAN
            repo.save(new CarModel("NISSAN", "ALTIMA", "Sedan"));
            repo.save(new CarModel("NISSAN", "MAXIMA", "Sedan"));
            repo.save(new CarModel("NISSAN", "ROGUE", "SUV"));
            repo.save(new CarModel("NISSAN", "PATHFINDER", "SUV"));

// HYUNDAI
            repo.save(new CarModel("HYUNDAI", "ELANTRA", "Sedan"));
            repo.save(new CarModel("HYUNDAI", "SONATA", "Sedan"));
            repo.save(new CarModel("HYUNDAI", "TUCSON", "SUV"));
            repo.save(new CarModel("HYUNDAI", "SANTA_FE", "SUV"));

// KIA
            repo.save(new CarModel("KIA", "RIO", "Sedan"));
            repo.save(new CarModel("KIA", "OPTIMA", "Sedan"));
            repo.save(new CarModel("KIA", "SPORTAGE", "SUV"));
            repo.save(new CarModel("KIA", "SORRENTO", "SUV"));

// MAZDA
            repo.save(new CarModel("MAZDA", "MAZDA3", "Sedan"));
            repo.save(new CarModel("MAZDA", "MAZDA6", "Sedan"));
            repo.save(new CarModel("MAZDA", "CX5", "SUV"));
            repo.save(new CarModel("MAZDA", "CX9", "SUV"));

// JEEP
            repo.save(new CarModel("JEEP", "WRANGLER", "SUV"));
            repo.save(new CarModel("JEEP", "GRAND_CHEROKEE", "SUV"));
            repo.save(new CarModel("JEEP", "COMPASS", "SUV"));

// VOLVO
            repo.save(new CarModel("VOLVO", "S60", "Sedan"));
            repo.save(new CarModel("VOLVO", "S90", "Sedan"));
            repo.save(new CarModel("VOLVO", "XC40", "SUV"));
            repo.save(new CarModel("VOLVO", "XC60", "SUV"));
            repo.save(new CarModel("VOLVO", "XC90", "SUV"));

// PORSCHE
            repo.save(new CarModel("PORSCHE", "_911", "Coupe"));
            repo.save(new CarModel("PORSCHE", "CAYENNE", "SUV"));
            repo.save(new CarModel("PORSCHE", "MACAN", "SUV"));
            repo.save(new CarModel("PORSCHE", "PANAMERA", "Sedan"));

// LEXUS
            repo.save(new CarModel("LEXUS", "IS", "Sedan"));
            repo.save(new CarModel("LEXUS", "ES", "Sedan"));
            repo.save(new CarModel("LEXUS", "RX", "SUV"));
            repo.save(new CarModel("LEXUS", "NX", "SUV"));

// SUBARU
            repo.save(new CarModel("SUBARU", "IMPREZA", "Sedan"));
            repo.save(new CarModel("SUBARU", "LEGACY", "Sedan"));
            repo.save(new CarModel("SUBARU", "FORESTER", "SUV"));
            repo.save(new CarModel("SUBARU", "OUTBACK", "Wagon"));

// MITSUBISHI
            repo.save(new CarModel("MITSUBISHI", "LANCER", "Sedan"));
            repo.save(new CarModel("MITSUBISHI", "OUTLANDER", "SUV"));
            repo.save(new CarModel("MITSUBISHI", "ECLIPSE_CROSS", "SUV"));

// FIAT
            repo.save(new CarModel("FIAT", "_500", "Hatchback"));
            repo.save(new CarModel("FIAT", "PUNTO", "Hatchback"));
            repo.save(new CarModel("FIAT", "TIPO", "Sedan"));

// RENAULT
            repo.save(new CarModel("RENAULT", "CLIO", "Hatchback"));
            repo.save(new CarModel("RENAULT", "MEGANE", "Sedan"));
            repo.save(new CarModel("RENAULT", "KOLEOS", "SUV"));
        }
    }
}