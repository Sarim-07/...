package homeservicessystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private String bookingId;
    private String customerId;
    private String providerId;
    private String serviceId;
    private LocalDateTime bookingDateTime;
    private String status; // Pending, Accepted, Rejected, Completed, Cancelled
    private String notes;
    private int rating; // 0 = not rated
    private String customerName;
    private String providerName;
    private String serviceName;
    private double totalPrice;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    public Booking(String bookingId, String customerId, String providerId, String serviceId,
                   LocalDateTime bookingDateTime, String notes,
                   String customerName, String providerName, String serviceName, double totalPrice) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.providerId = providerId;
        this.serviceId = serviceId;
        this.bookingDateTime = bookingDateTime;
        this.status = "Pending";
        this.notes = notes;
        this.rating = 0;
        this.customerName = customerName;
        this.providerName = providerName;
        this.serviceName = serviceName;
        this.totalPrice = totalPrice;
    }

    public String getBookingId() { return bookingId; }
    public String getCustomerId() { return customerId; }
    public String getProviderId() { return providerId; }
    public String getServiceId() { return serviceId; }
    public LocalDateTime getBookingDateTime() { return bookingDateTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getCustomerName() { return customerName; }
    public String getProviderName() { return providerName; }
    public String getServiceName() { return serviceName; }
    public double getTotalPrice() { return totalPrice; }

    public String getFormattedDateTime() { return bookingDateTime.format(FORMATTER); }
    public String getFormattedPrice() { return String.format("PKR %.0f", totalPrice); }

    @Override
    public String toString() {
        return bookingId + " | " + serviceName + " | " + status;
    }
}
