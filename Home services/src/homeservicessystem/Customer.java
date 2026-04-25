package homeservicessystem;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private String address;
    private List<Booking> bookingHistory;

    public Customer(String userId, String name, String email, String password, String phone, String address) {
        super(userId, name, email, password, phone);
        this.address = address;
        this.bookingHistory = new ArrayList<>();
    }

    @Override
    public String getUserType() { return "Customer"; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Booking> getBookingHistory() { return bookingHistory; }

    public void addBooking(Booking booking) {
        bookingHistory.add(booking);
    }

    public List<Booking> getActiveBookings() {
        List<Booking> active = new ArrayList<>();
        for (Booking b : bookingHistory) {
            if (!b.getStatus().equals("Completed") && !b.getStatus().equals("Cancelled")) {
                active.add(b);
            }
        }
        return active;
    }
}
