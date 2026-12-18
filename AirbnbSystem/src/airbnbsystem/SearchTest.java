package airbnbsystem;

import airbnbsystem.Property.Lease;
import airbnbsystem.Property.Property;
import airbnbsystem.Search.Search;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SearchTest {

    // Build the property with setters, because the big constructor calls
    // saveToCSV() and would duplicate rows in Properties.csv on every run
    static Property makeProperty(int id, String location, double price) {
        Property p = new Property();
        p.setId(id);
        p.setLocation(location);
        p.setPricePerNight(price);
        return p;
    }

    // Print the ids of the properties found (or a message if the list is empty)
    static void printResults(String label, List<Property> results) {
        System.out.print(label + " -> ");
        if (results.isEmpty()) {
            System.out.println("no properties");
            return;
        }
        for (Property p : results) {
            System.out.print("#" + p.getId() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // ===== Properties =====
        List<Property> properties = new ArrayList<>();
        properties.add(makeProperty(1, "Cairo", 1200));
        properties.add(makeProperty(2, "Cairo", 3000));
        properties.add(makeProperty(3, "Alex", 900));
        properties.add(makeProperty(4, "Cairo", 800));

        // ===== Leases: property 1 is booked from 10/12 to 15/12 =====
        List<Lease> leases = new ArrayList<>();
        Lease lease = new Lease(1, 1, 5,
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 15), 1200);
        leases.add(lease);

        // ===== Test 1: search dates overlap with the booking =====
        Search s1 = new Search("Cairo", 500, 2000,
                LocalDate.of(2026, 12, 12), LocalDate.of(2026, 12, 18));
        printResults("Test 1 (overlap 12->18)", s1.search(properties, leases));

        // ===== Test 2: search starts exactly on the booking's end date =====
        Search s2 = new Search("Cairo", 500, 2000,
                LocalDate.of(2026, 12, 15), LocalDate.of(2026, 12, 18));
        printResults("Test 2 (start 15)", s2.search(properties, leases));

        // ===== Test 3: search dates are before the booking =====
        Search s3 = new Search("Cairo", 500, 2000,
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5));
        printResults("Test 3 (before booking)", s3.search(properties, leases));

        // ===== Test 4: a city with no properties =====
        Search s4 = new Search("Giza", 500, 2000,
                LocalDate.of(2026, 12, 12), LocalDate.of(2026, 12, 18));
        printResults("Test 4 (Giza)", s4.search(properties, leases));

        // ===== Test 5: lowercase city name (case-insensitive match) =====
        Search s5 = new Search("cairo", 500, 2000,
                LocalDate.of(2026, 12, 12), LocalDate.of(2026, 12, 18));
        printResults("Test 5 (lowercase)", s5.search(properties, leases));

        // ===== Test 6: after cancelling the booking =====
        lease.terminate();
        printResults("Test 6 (after cancel)", s1.search(properties, leases));

        // ===== Test 7: invalid data must throw an exception =====
        try {
            new Search("Cairo", 500, 2000,
                    LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 12));
        } catch (IllegalArgumentException e) {
            System.out.println("Test 7 caught: " + e.getMessage());
        }
    }
}