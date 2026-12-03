
import model.Car;
import factory.CarFactory;

// Client class
public class FactoryPatternDemo {

    public static void main(String[] args) {

        Car car1 = CarFactory.getCar("sedan");
        car1.displaySpecifications();

        Car car2 = CarFactory.getCar("suv");
        car2.displaySpecifications();

        Car car3 = CarFactory.getCar("hatchback");
        car3.displaySpecifications();
    }
}