package service;

public class RegistrationService {
     public RegistrationService() {
    }

    public double calculateRegistrationCharge(double price, double rate) {

        if (price < 0 || rate < 0 || rate > 100) {
            throw new IllegalArgumentException("Invalid input");
        }

        return price * rate / 100;
    }

    public double calculateFinalCost(double price, double rate) {

        double charge = calculateRegistrationCharge(price, rate);

        return price + charge;
    }
    
}
