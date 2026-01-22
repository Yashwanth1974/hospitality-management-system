package Test;

import java.sql.Connection;
import util.DatabaseConnector;

public class DBTest {

    public static void main(String[] args) {
        Connection con = DatabaseConnector.getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully");
        } else {
            System.out.println("Database Connection Failed");
        }
    }
}
