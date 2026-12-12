
package model;

public class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType;

    // Constructor
    public Car(int vehicleId, String brand, String model,
               double price, int engineCC, int stockQuantity,
               int numberOfDoors, String fuelType) {

        super(vehicleId, brand, model, price, engineCC, stockQuantity);

        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public void displayDetails() {
        System.out.println("----- CAR DETAILS -----");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }
}
