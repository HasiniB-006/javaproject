
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class RegistrationDatabase {

    private static final String URL =
        "jdbc:sqlite:" +
        System.getenv().getOrDefault(
            "AUTOZEN_SQLITE_PATH",
            "registration.db"
        );

    public static void saveRegistration(
            String vehicleName,
            double price,
            String region,
            double rate,
            double charge,
            double finalCost) {

        String sql = "CREATE TABLE IF NOT EXISTS registration_history ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "vehicle_name TEXT, "
                + "price REAL, "
                + "region TEXT, "
                + "rate REAL, "
                + "charge REAL, "
                + "final_cost REAL)";

        try (Connection con = DriverManager.getConnection(URL);
             PreparedStatement create = con.prepareStatement(sql)) {

            create.executeUpdate();

            String insert = "INSERT INTO registration_history "
                    + "(vehicle_name, price, region, rate, charge, final_cost) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insert)) {

                ps.setString(1, vehicleName);
                ps.setDouble(2, price);
                ps.setString(3, region);
                ps.setDouble(4, rate);
                ps.setDouble(5, charge);
                ps.setDouble(6, finalCost);

                ps.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

    

