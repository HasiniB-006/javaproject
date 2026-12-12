
package model;

public class Bike extends Vehicle {

    private String bikeType;
    private boolean hasABS;

    // Constructor
    public Bike(int vehicleId, String brand, String model,
                double price, int engineCC, int stockQuantity,
                String bikeType, boolean hasABS) {

        super(vehicleId, brand, model, price, engineCC, stockQuantity);

        this.bikeType = bikeType;
        this.hasABS = hasABS;
    }

    public String getBikeType() {
        return bikeType;
    }

    public boolean getHasABS() {
        return hasABS;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- BIKE DETAILS -----");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
        System.out.println("ABS Available: " + (hasABS ? "Yes" : "No"));
    }
}
