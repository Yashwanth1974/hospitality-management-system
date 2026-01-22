package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import entity.Hotel;
import util.DatabaseConnector;

public class HotelDAO {

    public void addHotel(Hotel hotel) {
        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "INSERT INTO hotels(name, location, amenities) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, hotel.getName());
            ps.setString(2, hotel.getLocation());
            ps.setString(3, hotel.getAmenities());

            ps.executeUpdate();
            con.close();

            System.out.println("Hotel added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
