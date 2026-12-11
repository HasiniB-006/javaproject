
import service.RegistrationService;

public class RegistrationTest {

    public static void main(String[] args) {

        RegistrationService rs =
                new RegistrationService();

        double price = 1000000;
        double rate = 10;

        double charge =
                rs.calculateRegistrationCharge(price, rate);

        double total =
                rs.calculateFinalCost(price, rate);

        System.out.println("Vehicle Price: " + price);
        System.out.println("Registration Charge: " + charge);
        System.out.println("Final Cost: " + total);
    }
}
