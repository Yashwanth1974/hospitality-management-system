package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import entity.Reservation;
import util.DatabaseConnector;

public class ReservationDAO {

    // ADD RESERVATION
    public void addReservation(Reservation reservation) {
        try {
            Connection con = DatabaseConnector.getConnection();

            String sql = "INSERT INTO reservations (guest_id, room_id, check_in, check_out, total_price) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, reservation.getGuestId());
            ps.setInt(2, reservation.getRoomId());
            ps.setDate(3, reservation.getCheckIn());
            ps.setDate(4, reservation.getCheckOut());
            ps.setDouble(5, reservation.getTotalPrice());

            ps.executeUpdate();

            // Update room status to BOOKED
            new RoomDAO().updateRoomStatus(reservation.getRoomId(), "Booked");

            con.close();

            System.out.println("Reservation added successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
