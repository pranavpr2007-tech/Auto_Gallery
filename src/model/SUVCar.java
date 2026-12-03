
package model;

// SUV Car implementation
public class SUVCar implements Car {

    @Override
    public void displaySpecifications() {
        System.out.println("SUV Car: Spacious, high ground clearance, suitable for off-road.");
    }

    @Override
    public String getName() {
        return "Hyundai Creta";
    }

    @Override
    public String getCategory() {
        return "SUV";
    }

    @Override
    public String getFuelType() {
        return "Petrol / Diesel";
    }

    @Override
    public int getSeatingCapacity() {
        return 5;
    }
}
