package airbnbsystem.Property;

import java.time.LocalDate;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class RentalRequest {

    public enum Status {
        PENDING, APPROVED, REJECTED
    }
    private int id;
    private int tenantId;
    private int propertyId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Status status;

    public RentalRequest(int id, int tenantId, int propertyId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }

        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }

        if (id <= 0 || propertyId <= 0 || tenantId <= 0) {
            throw new IllegalArgumentException("All IDs must be positive.");
        }

        this.tenantId = tenantId;
        this.id = id;
        this.propertyId = propertyId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = Status.PENDING;
    }

    public int getId() {
        return id;
    }

    public int getTenantId() {
        return tenantId;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Status getStatus() {
        return status;
    }

    public void reject() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("This request has already been processed.");
        }

        this.status = Status.REJECTED;
    }

    public Lease approve(int leaseId, double pricePerNight) {
        if (status != Status.PENDING) {
            throw new IllegalStateException("This request has already been processed.");
        }

        Lease lease = new Lease(leaseId, propertyId, tenantId, startDate, endDate, pricePerNight);
        this.status = Status.APPROVED;
        return lease;
    }

    public void saveToCSV() {
        try (PrintWriter out = new PrintWriter(new FileWriter("RentalRequests.csv", true))) {
            out.println(id + "," + tenantId + "," + propertyId + ","
                    + startDate + "," + endDate + "," + status);
        } catch (IOException e) {
            System.out.println("Error saving RentalRequest to CSV: " + e.getMessage());
        }
    }

}
