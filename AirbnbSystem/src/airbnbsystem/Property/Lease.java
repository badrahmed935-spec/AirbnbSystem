package airbnbsystem.Property;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Lease {

    private int id;
    private int propertyId;
    private int tenantId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double pricePerNight;
    private boolean active;

    public Lease(int id, int propertyId, int tenantId, LocalDate startDate, LocalDate endDate, double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive.");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }

        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }

        if (id <= 0 || propertyId <= 0 || tenantId <= 0) {
            throw new IllegalArgumentException("All IDs must be positive.");
        }
        this.id = id;
        this.propertyId = propertyId;
        this.tenantId = tenantId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePerNight = pricePerNight;
        this.active = true;

    }

    public int getId() {
        return id;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public int getTenantId() {
        return tenantId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isActive() {
        return active;
    }

    public long getNights() {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public double getTotalPrice() {
        return pricePerNight * getNights();
    }

    public void terminate() {
        if (!active) {
            throw new IllegalStateException("The lease has already been cancelled.");
        }
        active = false;
    }

    public void saveToCSV() {
        try (PrintWriter out = new PrintWriter(new FileWriter("Leases.csv", true))) {
            out.println(id + "," + propertyId + "," + tenantId + ","
                    + startDate + "," + endDate + "," + pricePerNight + "," + active);
        } catch (IOException e) {
            System.out.println("Error saving Lease to CSV: " + e.getMessage());
        }
    }
}
