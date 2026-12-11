
package service;

public class RegistrationService {

    public double calculateRegistrationCharge(
            double vehiclePrice, double rate) {

        if (vehiclePrice < 0 || rate < 0 || rate > 100) {
            throw new IllegalArgumentException("Invalid input");
        }

        return vehiclePrice * rate / 100;
    }

    public double calculateFinalCost(
            double vehiclePrice, double rate) {

        double charge = calculateRegistrationCharge(
                vehiclePrice, rate);

        return vehiclePrice + charge;
    }
}
