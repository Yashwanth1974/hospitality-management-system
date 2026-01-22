package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;

import dao.*;
import entity.*;



public class Main extends JFrame implements ActionListener {

    JButton btnHotel, btnRoom, btnGuest, btnReservation;

    public Main() {

        setTitle("Hospitality Management System");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 10, 10));

        btnHotel = new JButton("Add Hotel");
        btnRoom = new JButton("Add Room");
        btnGuest = new JButton("Add Guest");
        btnReservation = new JButton("Make Reservation");

        btnHotel.addActionListener(this);
        btnRoom.addActionListener(this);
        btnGuest.addActionListener(this);
        btnReservation.addActionListener(this);

        add(btnHotel);
        add(btnRoom);
        add(btnGuest);
        add(btnReservation);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // 1️⃣ ADD HOTEL
        if (e.getSource() == btnHotel) {
            String name = JOptionPane.showInputDialog(this, "Hotel Name:");
            String location = JOptionPane.showInputDialog(this, "Location:");
            String amenities = JOptionPane.showInputDialog(this, "Amenities:");

            if (name != null) {
                Hotel hotel = new Hotel(0, name, location, amenities);
                new HotelDAO().addHotel(hotel);
                JOptionPane.showMessageDialog(this, "Hotel Added Successfully");
            }
        }

        // 2️⃣ ADD ROOM
        else if (e.getSource() == btnRoom) {
            try {
                int hotelId = Integer.parseInt(
                        JOptionPane.showInputDialog(this, "Hotel ID:"));
                String roomNo = JOptionPane.showInputDialog(this, "Room Number:");
                String type = JOptionPane.showInputDialog(this, "Room Type:");
                double price = Double.parseDouble(
                        JOptionPane.showInputDialog(this, "Price per Day:"));

                Room room = new Room(0, hotelId, roomNo, type, price, "Available");
                new RoomDAO().addRoom(room);

                JOptionPane.showMessageDialog(this, "Room Added Successfully");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Room Details");
            }
        }

        // 3️⃣ ADD GUEST
        else if (e.getSource() == btnGuest) {
            String name = JOptionPane.showInputDialog(this, "Guest Name:");
            String email = JOptionPane.showInputDialog(this, "Email:");
            String phone = JOptionPane.showInputDialog(this, "Phone:");

            if (name != null) {
                Guest guest = new Guest(0, name, email, phone);
                new GuestDAO().addGuest(guest);
                JOptionPane.showMessageDialog(this, "Guest Added Successfully");
            }
        }

        // 4️⃣ MAKE RESERVATION (WITH PRICE CALCULATION)
        else if (e.getSource() == btnReservation) {
            try {
                int guestId = Integer.parseInt(
                        JOptionPane.showInputDialog(this, "Guest ID:"));
                int roomId = Integer.parseInt(
                        JOptionPane.showInputDialog(this, "Room ID:"));

                Date checkIn = Date.valueOf(
                        JOptionPane.showInputDialog(this, "Check-in (YYYY-MM-DD):"));
                Date checkOut = Date.valueOf(
                        JOptionPane.showInputDialog(this, "Check-out (YYYY-MM-DD):"));

                // Calculate days
                long days = (checkOut.getTime() - checkIn.getTime())
                        / (1000 * 60 * 60 * 24);

                if (days <= 0) {
                    JOptionPane.showMessageDialog(this, "Invalid dates");
                    return;
                }

                // Fetch room price
                RoomDAO roomDAO = new RoomDAO();
                double pricePerDay = roomDAO.getRoomPrice(roomId);

                double totalPrice = pricePerDay * days;

                Reservation reservation = new Reservation(
                        0, guestId, roomId, checkIn, checkOut, totalPrice);

                new ReservationDAO().addReservation(reservation);

                JOptionPane.showMessageDialog(
                        this,
                        "Reservation Successful\nTotal Price: ₹" + totalPrice
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Error: Check IDs and Date Format");
            }
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
