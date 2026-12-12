
package model;

public class Vehicle {

    private int vehicleId;
    private String brand;
    private String model;
    private double price;
    private int engineCC;
    private int stockQuantity;

    // Constructor
    public Vehicle(int vehicleId, String brand, String model,
                   double price, int engineCC, int stockQuantity) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.engineCC = engineCC;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setEngineCC(int engineCC) {
        this.engineCC = engineCC;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // Display vehicle details
    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Engine CC: " + engineCC);
        System.out.println("Stock Quantity: " + stockQuantity);
    }
}
