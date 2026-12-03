
package model;

// Hatchback Car implementation
public class HatchbackCar implements Car {

    @Override
    public void displaySpecifications() {
        System.out.println("Hatchback Car: Compact, economical, city-friendly.");
    }

    @Override
    public String getName() {
        return "Maruti Swift";
    }

    @Override
    public String getCategory() {
        return "Hatchback";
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
