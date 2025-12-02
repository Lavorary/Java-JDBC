package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataSource {
    public static Connection getConnection()  {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost/transaction",
                    "postgres",
                    "postgres"
            );
        } catch (SQLException e) {
            return null;
        }
    }
}
