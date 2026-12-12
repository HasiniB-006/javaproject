
package model;

public class Truck extends Vehicle {

    private double loadCapacity;
    private int numberOfWheels;

    // Constructor
    public Truck(int vehicleId, String brand, String model,
                 double price, int engineCC, int stockQuantity,
                 double loadCapacity, int numberOfWheels) {

        super(vehicleId, brand, model, price, engineCC, stockQuantity);

        this.loadCapacity = loadCapacity;
        this.numberOfWheels = numberOfWheels;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- TRUCK DETAILS -----");
        super.displayDetails();
        System.out.println("Load Capacity: " + loadCapacity + " tonnes");
        System.out.println("Number of Wheels: " + numberOfWheels);
    }
}
