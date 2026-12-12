
package dao;

import model.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SearchDAO {

    public List<Vehicle> searchVehicles(
            String keyword,
            String vehicleType,
            Double maxPrice,
            Integer minEngineCC,
            Integer maxEngineCC) {

        List<Vehicle> vehicles = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT * FROM vehicles WHERE 1=1"
        );

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (brand LIKE ? OR model LIKE ?)");
        }

        if (vehicleType != null && !vehicleType.equalsIgnoreCase("All")) {
            sql.append(" AND vehicle_type = ?");
        }

        if (maxPrice != null) {
            sql.append(" AND price <= ?");
        }

        if (minEngineCC != null) {
            sql.append(" AND engine_cc >= ?");
        }

        if (maxEngineCC != null) {
            sql.append(" AND engine_cc <= ?");
        }

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return vehicles;

            try (PreparedStatement ps =
                    con.prepareStatement(sql.toString())) {

                int index = 1;

                if (keyword != null && !keyword.trim().isEmpty()) {
                    String search = "%" + keyword.trim() + "%";
                    ps.setString(index++, search);
                    ps.setString(index++, search);
                }

                if (vehicleType != null &&
                        !vehicleType.equalsIgnoreCase("All")) {
                    ps.setString(index++, vehicleType);
                }

                if (maxPrice != null) {
                    ps.setDouble(index++, maxPrice);
                }

                if (minEngineCC != null) {
                    ps.setInt(index++, minEngineCC);
                }

                if (maxEngineCC != null) {
                    ps.setInt(index++, maxEngineCC);
                }

                try (ResultSet rs = ps.executeQuery()) {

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
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return vehicles;
    }
}
