package entity;

public class Room {

    private int roomId;
    private int hotelId;
    private String roomNumber;
    private String type;
    private double price;
    private String status;

    // Default constructor
    public Room() {}

    // ✅ PARAMETERIZED CONSTRUCTOR (THIS FIXES ERROR)
    public Room(int roomId, int hotelId, String roomNumber,
                String type, double price, String status) {
        this.roomId = roomId;
        this.hotelId = hotelId;
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.status = status;
    }

    public int getRoomId() {
        return roomId;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }
}
