package homeservicessystem;

public class Service {
    private String serviceId;
    private String name;
    private String category;
    private double price;
    private int durationMinutes;
    private String description;
    private String providerId;

    public Service(String serviceId, String name, String category, double price,
                   int durationMinutes, String description, String providerId) {
        this.serviceId = serviceId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.providerId = providerId;
    }

    public String getServiceId() { return serviceId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getProviderId() { return providerId; }

    public String getFormattedPrice() { return String.format("PKR %.0f", price); }
    public String getFormattedDuration() {
        if (durationMinutes < 60) return durationMinutes + " min";
        return (durationMinutes / 60) + "h " + (durationMinutes % 60) + "min";
    }

    @Override
    public String toString() { return name + " - " + getFormattedPrice(); }
}
