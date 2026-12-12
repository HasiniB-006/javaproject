
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/autozen";

    private static final String USER = "autozen_user";

    private static final String PASSWORD =
            System.getenv("AUTOZEN_DB_PASSWORD");

    public static Connection getConnection() {

        try {
            if (PASSWORD == null || PASSWORD.isBlank()) {
                throw new SQLException(
                    "AUTOZEN_DB_PASSWORD environment variable is not set."
                );
            }

            // Explicitly register MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("MySQL Database Connected Successfully!");

            return connection;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
