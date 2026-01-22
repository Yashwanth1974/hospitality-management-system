package entity;

import java.sql.Date;

public class Reservation {

    private int reservationId;
    private int guestId;
    private int roomId;
    private Date checkIn;
    private Date checkOut;
    private double totalPrice;

    // DEFAULT CONSTRUCTOR
    public Reservation() {
    }

    // PARAMETERIZED CONSTRUCTOR (USED IN Main.java)
    public Reservation(int reservationId,
                       int guestId,
                       int roomId,
                       Date checkIn,
                       Date checkOut,
                       double totalPrice) {

        this.reservationId = reservationId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    // GETTERS AND SETTERS

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(Date checkIn) {
        this.checkIn = checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(Date checkOut) {
        this.checkOut = checkOut;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
