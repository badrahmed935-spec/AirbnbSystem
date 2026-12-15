/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Users;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import airbnbsystem.Property.Property;
import java.io.File;
/**
 *
 * 
 */
public class Owner extends User {
    private List<Property> ownedProperties =new ArrayList<>();
    private double rating=0.0;
    private boolean verifiedHost =false;
    private double totalEarnings =0.0;
    private static int totalOwners = 0;
    private int ratingCount = 0;

    
    public Owner(){
        totalOwners+=1;
    }
    public Owner(int ID, String name, String email, String password, String phone){
        super(ID,name,email,password,phone);
        totalOwners+=1;
        saveToCSV();
    }

    public List<Property> getOwnedProperties() {
        return ownedProperties;
    }

    public void setOwnedProperties(List<Property> ownedProperties) {
        this.ownedProperties = ownedProperties;
    }

    public double getRating() {
        return rating;
    }
    
    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }
    
    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isVerifiedHost() {
        return verifiedHost;
    }

    public void setVerifiedHost(boolean verifiedHost) {
        this.verifiedHost = verifiedHost;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    public static int getTotalOwners() {
        return totalOwners;
    }

    public static void setTotalOwners(int totalOwners) {
        Owner.totalOwners = totalOwners;
    }
    @Override
     public String getRole() {
    return "OWNER";
  }
    @Override
    public void saveToCSV() {
    try (PrintWriter out = new PrintWriter(new FileWriter("Users.csv", true))) {
        out.println(super.getID() + "," + getRole() + "," + super.getName() + "," + super.getEmail() + "," + super.getPassword() + "," + super.getPhone());
        System.out.println("Saving to: " + new File("Users.csv").getAbsolutePath());
    } catch (IOException e) {
        System.out.println("Error saving Owner to CSV: " + e.getMessage());
    }
 }
    public void verifyHost() {
    this.verifiedHost = true;
   }
    public void addProperty(Property p) {
    if (p == null) {
        System.out.println("Property cannot be null");
        return;
    }
    for (Property existing : ownedProperties) {
        if (existing.getId() == p.getId()) {
            System.out.println("Property already exists in owner's list");
            return;
        }
    }
      p.setOwner(this);
      p.setOwnerid(this.getID());
      ownedProperties.add(p);
   }
    
    public boolean removePropertyById(int propertyId) {
    for (int i = 0; i < ownedProperties.size(); i++) {
        if (ownedProperties.get(i).getId() == propertyId) {
            ownedProperties.remove(i);
            return true;
        }
    }
       System.out.println("Property with ID " + propertyId + " not found");
       return false;
   }
    
    public List<Property> getAvailableProperties() {
    List<Property> availableProperties = new ArrayList<>();
    for (int i = 0; i < ownedProperties.size(); i++) {
        Property prop = ownedProperties.get(i);
        if (prop.isAvailable()) {
            availableProperties.add(prop);
        }
      }
       return availableProperties;
    }
    
    public void addEarnings(double amount){
        if(amount>0){
            totalEarnings+=amount;
        }else{
            System.out.println("cannot add amount by nagative");
        }
    }
    public void updateRating(double newRating){
        if(newRating>0.0 && newRating<=5.0){
            rating = ((rating * ratingCount) + newRating) / (ratingCount + 1);
            ratingCount++;
        }else{
            System.out.println("cannot put this rating");
        }
    }

    public void displaySummary() {
    System.out.println("=== Owner Summary ===");
    System.out.println("ID: " + getID() + " | Name: " + getName());
    System.out.println("Rating: " + rating + " | Verified Host: " + verifiedHost);
    System.out.println("Total Earnings: " + totalEarnings + " | Owned Properties: " + ownedProperties.size());
}

    public void displayDetails() {
      System.out.println("=== Owner Details ===");
      System.out.println("ID: " + getID());
      System.out.println("Name: " + getName());
      System.out.println("Email: " + getEmail());
      System.out.println("Phone: " + getPhone());
      System.out.println("Verified Host: " + verifiedHost);
      System.out.println("Rating: " + rating + " (" + ratingCount + " reviews)");
      System.out.println("Total Earnings: " + totalEarnings);
      System.out.println("Owned Properties Count: " + ownedProperties.size());

    if (ownedProperties.isEmpty()) {
        System.out.println("No owned properties.");
    } else {
        System.out.println("Owned Properties:");
        for (Property p : ownedProperties) {
            System.out.println("  - [" + p.getId() + "] " + p.getTitle() + " (" + p.getLocation() + ") | Available: " + p.isAvailable());
        }
    }
}
    
}
