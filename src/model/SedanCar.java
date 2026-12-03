package model;

// Sedan Car implementation
public class SedanCar implements Car {
    @Override
    public void displaySpecifications() {
        System.out.println("Sedan Car: Comfortable, 4 doors, good mileage.");
    }

    @Override
    public String getName() {
        return "Honda City";
    }

    @Override
    public String getCategory() {
        return "Sedan";
    }

    @Override
    public String getFuelType() {
        return "Petrol";
    }

    @Override
    public int getSeatingCapacity() {
        return 5;
    }
}
