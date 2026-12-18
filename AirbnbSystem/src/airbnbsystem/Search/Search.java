package airbnbsystem.Search;

import airbnbsystem.Property.Lease;
import airbnbsystem.Property.Property;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Search {

    private String location;
    private double minPrice;
    private double maxPrice;
    private LocalDate startDate;
    private LocalDate endDate;

    public Search(String location, double minPrice, double maxPrice,
            LocalDate startDate, LocalDate endDate) {

        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Dates cannot be null.");
        }

        if (!endDate.isAfter(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }

        if (minPrice < 0 || minPrice > maxPrice) {
            throw new IllegalArgumentException("Invalid price range.");
        }

        this.location = location.trim();
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getLocation() {
        return location;
    }

    public double getMinPrice() {
        return minPrice;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    // Does one property match location and price?
    public boolean matches(Property p) {
        if (!p.getLocation().equalsIgnoreCase(location)) {
            return false;
        }

        if (p.getPricePerNight() < minPrice || p.getPricePerNight() > maxPrice) {
            return false;
        }

        return true;
    }

    // Is the property free during the searched dates?
    public boolean isAvailable(Property p, List<Lease> leases) {
        for (Lease lease : leases) {
            boolean sameProperty = lease.getPropertyId() == p.getId();
            boolean overlaps = startDate.isBefore(lease.getEndDate())
                    && endDate.isAfter(lease.getStartDate());

            if (sameProperty && lease.isActive() && overlaps) {
                return false;   // booked
            }
        }
        return true;
    }

    // Returns all properties that match AND are available
    public List<Property> search(List<Property> properties, List<Lease> leases) {
        List<Property> results = new ArrayList<>();

        for (Property p : properties) {
            if (matches(p) && isAvailable(p, leases)) {
                results.add(p);
            }
        }

        return results;
    }
}
