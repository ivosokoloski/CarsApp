package mk.ukim.finki.wp.shopapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import mk.ukim.finki.wp.shopapp.model.enums.LikedCarsStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
public class LikedCars {
    public LikedCars() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dateCreated;

    @ManyToOne
    private User user;

    @ManyToMany
    private List<Car> cars;

    @Enumerated(EnumType.STRING)
    private LikedCarsStatus status;

    public LikedCars(User user) {
        this.dateCreated = LocalDateTime.now();
        this.user = user;
        this.cars = new ArrayList<>();
        this.status = LikedCarsStatus.CREATED;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public List<Car> getCars() {
        return cars;
    }

    public LikedCarsStatus getStatus() {
        return status;
    }
}
