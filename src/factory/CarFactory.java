package factory;

import model.Car;
import model.SedanCar;
import model.SUVCar;
import model.HatchbackCar;

public class CarFactory {

    public static Car getCar(String carType) {

        if (carType == null) {
            return null;
        }

        if (carType.equalsIgnoreCase("sedan")) {
            return new SedanCar();
        } else if (carType.equalsIgnoreCase("suv")) {
            return new SUVCar();
        } else if (carType.equalsIgnoreCase("hatchback")) {
            return new HatchbackCar();
        }

        return null;
    }
}