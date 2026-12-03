package inventory;

import java.util.ArrayList;
import model.Car;
import factory.CarFactory;

public class CarInventory {
    public static ArrayList<Car> getAllCars() {
        ArrayList<Car> cars = new ArrayList<>();
        cars.add(CarFactory.getCar("suv"));
        cars.add(CarFactory.getCar("sedan"));
        cars.add(CarFactory.getCar("hatchback"));
        return cars;
    }
}
