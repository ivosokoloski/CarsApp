package mk.ukim.finki.wp.shopapp.model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "carModels")
public class CarModel {


    private String brand;
    private String carModel;
    private String bodyType;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public CarModel(String brand, String carModel, String bodyType) {
        this.brand = brand;
        this.carModel = carModel;
        this.bodyType = bodyType;
    }

    public CarModel() {

    }

    public String getBrand() {
        return brand;
    }

    public String getCarModel() {
        return carModel;
    }

    public String getBodyType() {
        return bodyType;
    }

    public Long getId() {
        return id;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public void setBodyType(String bodyType) {
        this.bodyType = bodyType;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
