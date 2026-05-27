package web.Car;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarService() {
        cars.add(new Car("audi", "silver", 2002));
        cars.add(new Car("bmw", "black", 2007));
        cars.add(new Car("merc", "gold", 2009));
        cars.add(new Car("audi", "purple", 2006));
        cars.add(new Car("haval", "bronze", 2004));
    }

    public List<Car> getCars(int count) {
        if (count >= 5) {
            return cars;
        } else {
            return cars.stream()
                    .limit(count)
                    .toList();
        }
    }

    public List<Car> getAllCars() {
        return cars;
    }
}
