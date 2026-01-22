package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import entity.Guest;
import util.DatabaseConnector;

public class GuestDAO {

    public void addGuest(Guest guest) {
        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "INSERT INTO guests(name, email, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, guest.getName());
            ps.setString(2, guest.getEmail());
            ps.setString(3, guest.getPhone());

            ps.executeUpdate();
            con.close();

            System.out.println("Guest added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
