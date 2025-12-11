package mk.ukim.finki.wp.shopapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

@Getter
@Data
@Entity
@Table(name = "cars")
public class Car {


    private String brand;
    private String carModel;
    private String bodyType;
    private double price;
    private String year;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;

    public Car(String brand, String carModel, String bodyType, Double price, String year) {
        this.brand = brand;
        this.carModel = carModel;
        this.bodyType = bodyType;
        this.price = price;

        this.year = year;
    }

    public Car(String brand, String model, String bodyType, String year, Double price) {

    }

    public Car() {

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

    public void setPrice(double price) {
        this.price = price;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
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

    public double getPrice() {
        return price;
    }

    public String getYear() {
        return year;
    }

    public Long getId() {
        return id;
    }
}
