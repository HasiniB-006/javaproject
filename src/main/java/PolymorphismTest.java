
import model.Vehicle;
import model.Car;
import model.Bike;
import model.Truck;

public class PolymorphismTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = new Vehicle[3];

        vehicles[0] = new Car(
            1, "Toyota", "Innova",
            2500000, 2393, 5, 4, "Diesel"
        );

        vehicles[1] = new Bike(
            2, "Honda", "Activa",
            85000, 110, 10, "Scooter", true
        );

        vehicles[2] = new Truck(
            3, "Tata", "Prima",
            3500000, 5000, 3, 15.5, 10
        );

        for (Vehicle v : vehicles) {
            v.displayDetails();
            System.out.println();
        }
    }
}
