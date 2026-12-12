
package dao;

import model.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    // ADD VEHICLE
    public boolean addVehicle(Vehicle vehicle, String vehicleType) {

        String sql = "INSERT INTO vehicles "
                + "(vehicle_type, brand, model, price, engine_cc, stock_quantity) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return false;

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, vehicleType);
                ps.setString(2, vehicle.getBrand());
                ps.setString(3, vehicle.getModel());
                ps.setDouble(4, vehicle.getPrice());
                ps.setInt(5, vehicle.getEngineCC());
                ps.setInt(6, vehicle.getStockQuantity());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DISPLAY ALL VEHICLES
    public List<Vehicle> getAllVehicles() {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Connection con = DatabaseConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Vehicle vehicle = new Vehicle(
                    rs.getInt("vehicle_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getDouble("price"),
                    rs.getInt("engine_cc"),
                    rs.getInt("stock_quantity")
                );

                vehicles.add(vehicle);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }
// UPDATE VEHICLE
public boolean updateVehicle(int vehicleId, double price, int stockQuantity) {

    String sql = "UPDATE vehicles SET price = ?, stock_quantity = ? "
               + "WHERE vehicle_id = ?";

    try (Connection con = DatabaseConnection.getConnection()) {

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, stockQuantity);
            ps.setInt(3, vehicleId);

            return ps.executeUpdate() > 0;
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
// DELETE VEHICLE
public boolean deleteVehicle(int vehicleId) {

    String sql = "DELETE FROM vehicles WHERE vehicle_id = ?";

    try (Connection con = DatabaseConnection.getConnection()) {

        if (con == null) return false;

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            return ps.executeUpdate() > 0;
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}
