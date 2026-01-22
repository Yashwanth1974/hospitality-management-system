package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnector {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospitality_db",
                "root",
                "Suji1981"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
