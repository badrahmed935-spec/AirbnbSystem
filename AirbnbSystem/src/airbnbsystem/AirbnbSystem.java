/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package airbnbsystem;

import airbnbsystem.Property.Lease;
import airbnbsystem.Property.Property;
import airbnbsystem.Property.RentalRequest;
import airbnbsystem.Users.Owner;
import airbnbsystem.Users.Tenant;
import airbnbsystem.Users.User;
import java.time.LocalDate;

/**
 *
 * @author USER
 */
public class AirbnbSystem {

    public static void main(String[] args) {

        System.out.println("=== 1. Creating Owner & Tenant (writes to Users.csv) ===");

        Owner owner1 = new Owner(101, "Badr Ahmed", "badr@example.com", "pass123", "01000000001");
        Tenant tenant1 = new Tenant(201, "Omar Hassan", "omar@example.com", "pass456", "01000000002", 5000.0);

        owner1.verifyHost();
        owner1.displaySummary();
        owner1.displayDetails();
        tenant1.displayDetails();

        // اختبار مرجع من الكلاس الأب User
        User baseRef = owner1;
        System.out.println("Role via User reference: " + baseRef.getRole());

        System.out.println("\n=== 2. Creating Properties & Linking with Owner ===");

        Property prop1 = new Property(301, 0, "Maadi Cozy Apartment", "Cairo", 1200.0, true);
        Property prop2 = new Property(302, 0, "Alexandria Sea View", "Alexandria", 1800.0, true);

        owner1.addProperty(prop1);
        owner1.addProperty(prop2);

        System.out.println("Available properties count for owner1: " + owner1.getAvailableProperties().size());
        prop1.displaySummary();
        if (prop1.getOwner() != null) {
            System.out.println("Linked Owner from Property: " + prop1.getOwner().getName() + " (ID: " + prop1.getOwnerid() + ")");
        }

        System.out.println("\n=== 3. Tenant Favorites, Booking & Wallet ===");
        tenant1.addToFavorites(prop1);
        tenant1.addToFavorites(prop1); // اختبار منع التكرار
        tenant1.addToFavorites(prop2);

        int nights = 3;
        double bookingCost = prop1.bookProperty(nights);
        if (bookingCost > 0 && tenant1.canAffort(bookingCost)) {
            tenant1.recordBooking(prop1);
            owner1.addEarnings(bookingCost);
            System.out.println("Booking confirmed! Updated owner earnings: " + owner1.getTotalEarnings());
        }

        System.out.println("Available properties after booking prop1: " + owner1.getAvailableProperties().size());
        prop1.markAsAvailable(); // إرجاع العقار متاحاً لاختبار الإتاحة
        System.out.println("Available properties after markAsAvailable(): " + owner1.getAvailableProperties().size());

        System.out.println("\n=== 4. Ratings & Final Details ===");
        owner1.updateRating(4.8);
        tenant1.updateRating(4.9);
        prop1.updateRating(4.7);

        owner1.displaySummary();
        tenant1.displayDetails();
        prop1.displaySummary();

//        //==============================================================//
//        System.out.println("------------------------------------------");
//        LocalDate a = LocalDate.of(2027, 1, 10);
//        LocalDate b = LocalDate.of(2027, 1, 13);
//
//        Lease ok = new Lease(1, 301, 201, a, b, 1200.0);
//        System.out.println(ok.getNights() + " nights, total " + ok.getTotalPrice());  // 3 nights, total 3600.0
//
//        try {
//            new Lease(2, 301, 201, b, a, 1200.0);       // التواريخ معكوسة
//        } catch (IllegalArgumentException e) {
//            System.out.println("Caught: " + e.getMessage());
//        }
//
//        ok.terminate();
//        try {
//            ok.terminate();                             // تاني مرة
//        } catch (IllegalStateException e) {
//            System.out.println("Caught: " + e.getMessage());
//        }
//        Lease l = new Lease(1, 301, 201, LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 13), 1200.0);
//        l.saveToCSV();
//        ok.saveToCSV(); 
        //==============================================================//
        System.out.println("------------------------------------------");

        RentalRequest r = new RentalRequest(1, 201, 301, LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 13));
        System.out.println(r.getStatus());                 // PENDING

        Lease l = r.approve(5, 1200.0);
        System.out.println(r.getStatus());                 // APPROVED
        System.out.println(l.getTotalPrice());             // 3600.0

        try {
            r.approve(6, 1200.0);                          // تاني مرة
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        RentalRequest r2 = new RentalRequest(2, 201, 301, LocalDate.of(2027, 2, 1), LocalDate.of(2027, 2, 3));
        try {
            r2.approve(7, -5);                             // سعر غلط
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(r2.getStatus());                // المفروض PENDING (بعد التصليح)
        r2.saveToCSV();
        r.saveToCSV();
    }
}
