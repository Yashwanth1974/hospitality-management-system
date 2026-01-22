package entity;

public class Hotel {

    private int hotelId;
    private String name;
    private String location;
    private String amenities;

    // Default constructor
    public Hotel() {}

    // Parameterized constructor (THIS FIXES YOUR ERROR)
    public Hotel(int hotelId, String name, String location, String amenities) {
        this.hotelId = hotelId;
        this.name = name;
        this.location = location;
        this.amenities = amenities;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getAmenities() {
        return amenities;
    }
}
