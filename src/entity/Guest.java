package entity;

public class Guest {

    private int guestId;
    private String name;
    private String email;
    private String phone;

    // Default constructor
    public Guest() {
    }

    // Parameterized constructor (VERY IMPORTANT)
    public Guest(int guestId, String name, String email, String phone) {
        this.guestId = guestId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
