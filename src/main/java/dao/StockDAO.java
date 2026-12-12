
package dao;

import java.sql.*;

public class StockDAO {

    // CHECK VEHICLE AVAILABILITY
    public String checkAvailability(int vehicleId) {

        String sql = "SELECT stock_quantity FROM vehicles "
                   + "WHERE vehicle_id = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return "Database connection failed";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, vehicleId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        int quantity = rs.getInt("stock_quantity");

                        if (quantity > 0) {
                            return "In Stock - " + quantity + " available";
                        } else {
                            return "Out of Stock";
                        }
                    }

                    return "Vehicle Not Found";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error checking stock";
        }
    }

    // UPDATE STOCK QUANTITY
    public boolean updateStock(int vehicleId, int quantity) {

        if (quantity < 0) return false;

        String sql = "UPDATE vehicles SET stock_quantity = ? "
                   + "WHERE vehicle_id = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return false;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, quantity);
                ps.setInt(2, vehicleId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
