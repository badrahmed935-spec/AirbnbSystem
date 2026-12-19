/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Property;

import airbnbsystem.Users.Owner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 */
public class Property {
    private int id;
    private int ownerid;
    private String title;
    private String location;
    private double pricePerNight;
    private boolean available = true;
    private double rating = 0.0;
    private int ratingCount = 0;
    private static int totalProperties;
    private Owner owner;
    public Property() {
        totalProperties+=1;
    }

    public Property(int id, int ownerid, String title, String location, double pricePerNight,boolean available) {
        this.id = id;
        this.ownerid = ownerid;
        this.title = title;
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.available=available;
        totalProperties+=1;
        saveToCSV();
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
        if (owner!=null){
            this.ownerid=owner.getID();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOwnerid() {
        return ownerid;
    }

    public void setOwnerid(int ownerid) {
        this.ownerid = ownerid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }

    public static int getTotalProperties() {
        return totalProperties;
    }

    public static void setTotalProperties(int totalProperties) {
        Property.totalProperties = totalProperties;
    }
      public void saveToCSV() {
    try (PrintWriter out = new PrintWriter(new FileWriter("Properties.csv", true))) {
        out.println(id + "," + ownerid + "," + title + "," + location + "," + pricePerNight );
    } catch (IOException e) {
        System.out.println("Error saving Property to CSV: " + e.getMessage());
    }
 }
      public void markAsBooked(){
          this.available=false;
      }
      public void markAsAvailable(){
          this.available=true;
      }
      
      public void updateRating(double newRating){
        if(newRating>0.0 && newRating<=5.0){
            rating = ((rating * ratingCount) + newRating) / (ratingCount + 1);
            ratingCount++;
        }else{
            System.out.println("cannot put this rating");
        }
    }
     public double bookProperty(int nights) {
    if (!available) {
        System.out.println("Property is not available for booking.");
        return 0.0;
    }
    if (nights <= 0) {
        System.out.println("Number of nights must be greater than 0.");
        return 0.0;
    }

    double totalCost = nights * pricePerNight;
    markAsBooked();
    System.out.println("Booked for " + nights + " nights. Total cost: " + totalCost);
    return totalCost;
}

    public void displaySummary() {
     System.out.println("=== Property Summary ===");
     System.out.println("ID: " + id);
     System.out.println("Title: " + title);
     System.out.println("Location: " + location);
     System.out.println("Price/Night: " + pricePerNight);
     System.out.println("Available: " + available);
     System.out.println("Rating: " + rating + " (" + ratingCount + " reviews)");
   }

    
    
}
