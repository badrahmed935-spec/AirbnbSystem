package airbnbsystem.Property;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class Lease {

    private final String id;
    private final int propertyId;
    private final int tenantId;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final double pricePerNight;
    private LeaseStatus status;

    public Lease(int propertyId, int tenantId, LocalDate startDate, LocalDate endDate, double pricePerNight) {
        this("LEASE-" + UUID.randomUUID(), propertyId, tenantId, startDate, endDate, pricePerNight, LeaseStatus.ACTIVE);
    }

    public Lease(int id, int propertyId, int tenantId, LocalDate startDate, LocalDate endDate, double pricePerNight) {
        this(String.valueOf(id), propertyId, tenantId, startDate, endDate, pricePerNight, LeaseStatus.ACTIVE);
    }

    public Lease(String tenantId, String propertyId) {
        this("LEASE-LOADED",
             Integer.parseInt(propertyId),
             Integer.parseInt(tenantId),
             LocalDate.now(),
             LocalDate.now().plusDays(1),
             1.0,
             LeaseStatus.ACTIVE);
    }

    public Lease(String id, int propertyId, int tenantId, LocalDate startDate, LocalDate endDate,
                 double pricePerNight, LeaseStatus status) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Lease ID cannot be null or blank.");
        }
        if (propertyId <= 0 || tenantId <= 0) {
            throw new IllegalArgumentException("Property ID and Tenant ID must be positive.");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }
        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price per night must be positive.");
        }

        this.id = id;
        this.propertyId = propertyId;
        this.tenantId = tenantId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePerNight = pricePerNight;
        this.status = (status != null) ? status : LeaseStatus.ACTIVE;
    }

    public String getId() {
        return id;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public int getTenantId() {
        return tenantId;
    }

    public String getPropertyID() {
        return String.valueOf(propertyId);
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

    public LeaseStatus getStatus() {
        return status;
    }

    public boolean isActive() {
        return status == LeaseStatus.ACTIVE;
    }

    public long getNights() {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public double getTotalPrice() {
        return pricePerNight * getNights();
    }

    public void terminate() {
        if (!isActive()) {
            throw new IllegalStateException("The lease has already been terminated.");
        }
        this.status = LeaseStatus.TERMINATED;
    }

    public void saveToCSV() {
        try (PrintWriter out = new PrintWriter(new FileWriter("Leases.csv", true))) {
            out.println(id + "," + propertyId + "," + tenantId + ","
                    + startDate + "," + endDate + "," + pricePerNight + "," + status);
        } catch (IOException e) {
            System.out.println("Error saving Lease to CSV: " + e.getMessage());
        }
    }
}