package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import entity.Room;
import util.DatabaseConnector;

public class RoomDAO {

    // ADD ROOM
    public void addRoom(Room room) {
        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "INSERT INTO rooms (hotel_id, room_number, type, price, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, room.getHotelId());
            ps.setString(2, room.getRoomNumber());
            ps.setString(3, room.getType());
            ps.setDouble(4, room.getPrice());
            ps.setString(5, room.getStatus());

            ps.executeUpdate();
            con.close();

            System.out.println("Room added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // FETCH ROOM PRICE (USED IN RESERVATION)
    public double getRoomPrice(int roomId) {
        double price = 0;

        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "SELECT price FROM rooms WHERE room_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roomId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                price = rs.getDouble("price");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return price;
    }

    // UPDATE ROOM STATUS (OPTIONAL BUT GOOD PRACTICE)
    public void updateRoomStatus(int roomId, String status) {
        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "UPDATE rooms SET status = ? WHERE room_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, roomId);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
